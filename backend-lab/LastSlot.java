import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;

/** Java 21. Force a check-then-act race without sleeps or random delays. */
public class LastSlot {
    private static final int REQUESTS = 40;

    enum Strategy { CHECK_THEN_SET, COMPARE_AND_SET }

    static int run(Strategy strategy) throws Exception {
        var owner = new AtomicReference<Integer>();
        var allRead = new CyclicBarrier(REQUESTS);
        List<Future<Boolean>> results = new ArrayList<>();

        try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= REQUESTS; i++) {
                final int id = i;
                results.add(pool.submit(() -> {
                    boolean sawVacancy = owner.get() == null;
                    // Force the same stale snapshot for all contenders.
                    allRead.await(10, TimeUnit.SECONDS);
                    if (!sawVacancy) return false;

                    if (strategy == Strategy.COMPARE_AND_SET) {
                        return owner.compareAndSet(null, id);
                    }
                    owner.set(id);
                    return true;
                }));
            }
            int confirmations = 0;
            for (var result : results) {
                if (result.get()) confirmations++;
            }
            if (owner.get() == null) throw new AssertionError("No owner recorded");
            return confirmations;
        }
    }

    public static void main(String[] args) throws Exception {
        for (var strategy : Strategy.values()) {
            int accepted = run(strategy);
            System.out.printf("%s: %d confirmed, %d rejected%n",
                    strategy, accepted, REQUESTS - accepted);
            int expected = strategy == Strategy.COMPARE_AND_SET ? 1 : REQUESTS;
            if (accepted != expected) throw new AssertionError(strategy);
        }
    }
}
