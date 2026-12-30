# Stock Tracking Application

A Java console app for managing products and tracking stock levels. The project follows a series of labs that build toward a full-stack inventory system.

**Stage 1 · Java Fundamentals · Lab 3 in progress**

The multi-product menu is working. The app stores up to 50 products in parallel arrays. Each run starts with three sample products. Changes are lost when the app closes.

## Run locally

From the project root, run the following command with a JDK installed. The project targets Java 21 and has been tested with OpenJDK 25.

```sh
java src/Main.java
```

The menu is in Turkish. No database or build tool is required.

| Option | Menu item | Action |
| --- | --- | --- |
| 1 | Ürün Ekle | Add a product with a code, name, price, quantity, and low-stock threshold |
| 2 | Ürünleri Listele | List all products and their stock levels |
| 3 | Ürün Ara | Find a product by code, ignoring case |
| 4 | Stok Girişi | Increase stock by a positive quantity |
| 5 | Stok Çıkışı | Remove available stock and warn when stock is low or depleted |
| 0 | Çıkış | Exit the application |

To try a low-stock alert, choose `5`, enter `URN-001`, then enter `10`. The tablet stock drops from 15 to its threshold of 5. Choose `2` to see the updated quantity.

## Remaining work for Lab 3

- Reject duplicate product codes, including codes that differ only in case.
- Reject negative prices and initial stock quantities.
- Simplify `main` and remove repeated product display logic.

## Roadmap

Lab 4 introduces `Product` and `InventoryService` to replace the parallel arrays. Later labs cover product updates and deletion, stock movement history, automated tests, PostgreSQL persistence, a Spring Boot REST API, a React interface, authentication, and deployment.

The planned toolset also includes Maven, HTML, CSS, JavaScript, and Docker.
