# Hibernate CRUD — Retail Inventory System

## Project Structure

```
hibernate-crud/
├── pom.xml                                         ← Maven dependencies (Hibernate, H2, JPA)
├── src/
│   └── main/
│       ├── java/com/retail/
│       │   ├── entity/Product.java                 ← Task 1 & 2: Entity + JPA annotations
│       │   ├── dao/ProductDAO.java                 ← Tasks 3–6: All CRUD operations
│       │   ├── util/HibernateUtil.java             ← SessionFactory singleton
│       │   └── main/MainApp.java                   ← Run this to see all tasks execute
│       └── resources/
│           └── hibernate.cfg.xml                   ← Hibernate + H2 database config
```

## How to Import & Run in STS

1. Extract the ZIP
2. **File → Import → Maven → Existing Maven Projects** → select `hibernate-crud` folder
3. Right-click `MainApp.java` → **Run As → Java Application**

## Tasks Covered

| Task | Description | File |
|------|-------------|------|
| 1 | Product entity with id, name, description, price, quantity | `Product.java` |
| 2 | Hibernate config + JPA annotations (@Entity, @Table, @Column) | `Product.java`, `hibernate.cfg.xml` |
| 3 | Insert 5 products using `session.save()` | `MainApp.java`, `ProductDAO.java` |
| 4 | Retrieve by ID using `session.get()` | `ProductDAO.java` |
| 5 | Update price and quantity using `session.update()` | `ProductDAO.java` |
| 6 | Delete discontinued product using `session.delete()` | `ProductDAO.java` |
| 7 | ID generation strategies (AUTO / IDENTITY / SEQUENCE) | `Product.java` (see comments) |

## Database

Uses **H2 in-memory database** — no installation required.
The table is auto-created when the application starts and dropped when it exits.

## ID Generation Strategies (Task 7)

Open `Product.java` and change the `@GeneratedValue` annotation:

```java
// STRATEGY 1: AUTO (default)
@GeneratedValue(strategy = GenerationType.AUTO)

// STRATEGY 2: IDENTITY
@GeneratedValue(strategy = GenerationType.IDENTITY)

// STRATEGY 3: SEQUENCE
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prod_seq")
@SequenceGenerator(name = "prod_seq", sequenceName = "product_seq", allocationSize = 1)
```

## GitHub Push (Task 8)

```bash
git init
git add .
git commit -m "Initial commit: Hibernate CRUD retail inventory"
git remote add origin https://github.com/YOUR_USERNAME/hibernate-crud.git
git branch -M main
git push -u origin main
```
