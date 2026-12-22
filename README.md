# Prerna Malviya

**Backend software engineer** · Java, Spring Boot and SQL · [LinkedIn](https://www.linkedin.com/in/prerna-malviya-567a34229/) · [Email](mailto:prernamalviya13@gmail.com)

At Capgemini, I built REST APIs with Spring Boot and optimised MySQL queries. I’m open to backend engineering roles.

A question that keeps coming up in my projects is **what happens when two requests arrive at the same time?** Here’s how I’ve explored it in payments, routing and search.

## Selected projects

### [RelayPay](https://github.com/prernamm9/RelayPay) · Offline payment simulator

A browser queues signed payments while offline. When it reconnects, the server uses payment IDs to prevent duplicate debits and locks wallets in a consistent order before moving funds.

[Ledger test](https://github.com/prernamm9/RelayPay/blob/main/src/test/java/pay/LedgerTest.java) · 24 simultaneous ₹1,000 payments compete for ₹10,000. Exactly 10 should succeed.

`Java` `Spring Boot` `PostgreSQL` `Kafka` `Redis`

### [LifeLane](https://github.com/prernamm9/LifeLane) · Mumbai ambulance dispatch simulator

LifeLane compares routes over Mumbai’s road network and reserves a simulated hospital slot until handover. Dispatchers, drivers and hospitals can follow the same trip from different views.

[Reservation test](https://github.com/prernamm9/LifeLane/blob/main/tests/check.py) · 40 requests compete for one cardiac care slot. Only one should get it.

`Java 21` `H2` `OpenStreetMap`

### [EchoFind](https://github.com/prernamm9/EchoFind) · Lost and found search

Search by photo, description, neighbourhood and date. An optional CLIP and FAISS pipeline ranks similar items. The person who posted the report reviews private evidence before either side sees contact details.

[Claim tests](https://github.com/prernamm9/EchoFind/blob/main/test_app.py) · If two approvals arrive together, only one claimant should receive the poster’s contact details. [View CI runs](https://github.com/prernamm9/EchoFind/actions)

`Python` `FastAPI` `SQLite` `CLIP` `FAISS`

## More work

[Book API](https://github.com/prernamm9/book-api) · A Spring Boot and Jsoup service that turns HTML book listings into a searchable, paginated REST API.
