# Product Management System

## About the Project

The Product Management System is a full-stack web application developed to manage products and inventory efficiently. It provides an interactive user interface and REST APIs for performing product management operations.

The system allows users to add, view, update, and delete products, manage product categories, monitor stock quantities, and generate inventory reports.

The application uses Spring Boot for backend development, MySQL and H2 for database management, and HTML, CSS, JavaScript, and Bootstrap for the frontend.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- REST API
- MySQL
- H2 Database
- HTML
- CSS
- JavaScript
- Bootstrap
- Maven

## Key Features

- Add, view, update, and delete products.
- Automatic category-based product IDs.
- Product category management.
- Product price and quantity validation.
- Low-stock monitoring.
- Minimum-price report.
- Category-based product report.
- Top-stock report.
- Interactive dashboard and inventory management.
- H2 and MySQL database support.

## Project Output Screenshots

### 1. ProductHub Homepage

![ProductHub Homepage](src/main/product%20output/product-hub-homepage.png)

### 2. Product Inventory

![Product Inventory](src/main/product%20output/product-hub-inventory.png)

### 3. Product List

![Product List](src/main/product%20output/product-hub-productlist.png)

### 4. Add Product

![Add Product](src/main/product%20output/product-hub-addproduct.png)

### 5. Edit Product

![Edit Product](src/main/product%20output/product-hub-editproduct.png)

### 6. Delete Product

![Delete Product](src/main/product%20output/product-hub-deleteproduct.png)

### 7. Product Reports

![Product Reports](src/main/product%20output/product-hub-reportproducts.png)

### 8. Settings

![Settings](src/main/product%20output/product-hub-seetings.png)

### 9. All Products - Localhost

![All Products](src/main/product%20output/localhost-products.png)

### 10. Product by ID - Localhost

![Product by ID](src/main/product%20output/localhost-products%28id2%29.png)

### 11. Electronics Products - Localhost

![Electronics Products](src/main/product%20output/localhost-products%28electronics%29.png)

### 12. Minimum Price Report - Localhost

![Minimum Price Report](src/main/product%20output/localhost-product%28min-1000%29.png)

### 13. Low Stock Report - Localhost

![Low Stock Report](src/main/product%20output/localhost-productlowquantity.png)

### 14. Maximum Quantity Report - Localhost

![Maximum Quantity](src/main/product%20output/localhost-maxquantity.png)

### 15. H2 SQL Database

![H2 Database](src/main/product%20output/h2-sql-database.png)

## API Endpoints

**Base URL:** `http://localhost:8080`

| No. | Operation | Method | Endpoint |
|---|---|---|---|
| 1 | Get All Products | GET | [`/api/v1/products`](http://localhost:8080/api/v1/products) |
| 2 | Get Product by ID | GET | [`/api/v1/products/2`](http://localhost:8080/api/v1/products/2) |
| 3 | Electronics Products | GET | [`/api/v1/products/reports/category?category=Electronics`](http://localhost:8080/api/v1/products/reports/category?category=Electronics) |
| 4 | Minimum Price Report | GET | [`/api/v1/products/reports/price?minPrice=1000`](http://localhost:8080/api/v1/products/reports/price?minPrice=1000) |
| 5 | Low Stock Report | GET | [`/api/v1/products/reports/low-stock`](http://localhost:8080/api/v1/products/reports/low-stock) |
| 6 | Top Stock Report | GET | [`/api/v1/products/reports/top-stock?limit=5`](http://localhost:8080/api/v1/products/reports/top-stock?limit=5) |
| 7 | Add Product | POST | `/api/v1/products` |
| 8 | Update Product | PUT | `/api/v1/products/{id}` |
| 9 | Delete Product | DELETE | `/api/v1/products/{id}` |

## Database

The application supports:

- MySQL Database
- H2 Database

**H2 Console:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

## Conclusion

The Product Management System provides an efficient way to manage product information, inventory, and stock reports through a user-friendly interface and RESTful APIs. The project demonstrates the practical implementation of Java, Spring Boot, database integration, and frontend web technologies.
