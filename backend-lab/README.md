# One slot, 40 requests

A hospital has one slot left. Forty dispatchers see it available, then all press **Reserve**. When you inspect the final record, it has exactly one owner. Can the system still have confirmed all 40 bookings?

**Yes. Count the confirmations as well as the records.** A later write can overwrite an earlier owner after the first caller has already been told they succeeded.

## Run the experiment

Download [LastSlot.java](./LastSlot.java) and run it with JDK 21 from the directory where you saved it.

```sh
java LastSlot.java
```

```text
CHECK_THEN_SET: 40 confirmed, 0 rejected
COMPARE_AND_SET: 1 confirmed, 39 rejected
```

The program starts 40 virtual threads. A barrier holds every request just after it checks availability. Once everyone has seen the empty slot, the barrier releases them. This forces the bad timing on every run without relying on sleeps.

| Step | Separate check and write | Compare and set |
| --- | --- | --- |
| A and B read the slot | Both see a vacancy | Both see a vacancy |
| A tries to reserve | A writes its ID and gets a confirmation | A changes the owner from empty to A |
| B tries to reserve | B overwrites A and gets a second confirmation | B expects an empty slot, so the write fails |
| Final record | B | A |

Even though each individual read and write on an `AtomicReference` is atomic, the pair leaves room for another writer. The fix is to confirm only when `owner.compareAndSet(null, id)` succeeds.

## What changes with two servers?

Two JVMs can each have their own empty reference. Both can win. A shared database can enforce the rule across instances. For a table with one row per slot, a conditional update could look like this:

```sql
UPDATE slots
SET owner_id = :request_id
WHERE slot_id = :slot_id AND owner_id IS NULL;
```

Check the affected row count. One row means the request acquired the slot. Return success only after commit. If zero rows changed, check whether this is a retry from the existing owner before reporting a conflict.

## Three tests worth reading

- [LifeLane · one remaining slot](https://github.com/prernamm9/LifeLane/blob/main/tests/check.py) checks that 40 HTTP requests produce one success and 39 conflicts.
- [RelayPay · limited balance](https://github.com/prernamm9/RelayPay/blob/main/src/test/java/pay/LedgerTest.java) tests a different constraint. Several debits may succeed as long as the total stays within the balance.
- [EchoFind · competing claims](https://github.com/prernamm9/EchoFind/blob/main/test_app.py) checks both the response codes and the final state of each claim.

**Try it yourself.** Change the capacity to three. How would you guarantee that three different callers receive confirmations? Then consider what should happen if one of those callers retries after losing the response.
