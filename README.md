# Hi, I'm Prerna Malviya 👋

I'm a software engineer focused on Java backend development. At Capgemini, I worked on REST APIs and database queries using Spring Boot and MySQL. I'm currently looking for backend engineering roles.

I like building small experiments around questions I run into while writing software. For example, if a payment goes through but the client never gets a response, how do you let the user retry without charging them twice?

## Selected projects

### [RelayPay](https://github.com/prernamm9/RelayPay) · Java, Spring Boot, PostgreSQL

A wallet simulator that queues signed payment requests offline and settles them when the connection returns. I used a double-entry ledger and payment IDs to keep retries from moving money twice.

[One concurrency test](https://github.com/prernamm9/RelayPay/blob/main/src/test/java/pay/LedgerTest.java) sends 24 requests for ₹1,000 each from a wallet holding ₹10,000. It checks that exactly 10 succeed and the balance ends at zero.

### [Book API](https://github.com/prernamm9/book-api) · Spring Boot, Jsoup

I turned the HTML pages of Books to Scrape into a REST API. You can look up a book, search by title or browse the catalogue 20 books at a time.

### [Smart Task Organizer](https://github.com/prernamm9/smartaskorganizer) · Java

A command-line task manager that saves tasks to a local file and loads them again on startup.

## Tools I use

- **Backend** — Java, Spring Boot, Spring Data JPA, SQL
- **Data and messaging** — MySQL, PostgreSQL, Redis, Kafka
- **Testing and development** — JUnit, Mockito, Postman, Git, Maven, Docker

[LinkedIn](https://www.linkedin.com/in/prerna-malviya-567a34229/) · [Email](mailto:prernamalviya13@gmail.com)
