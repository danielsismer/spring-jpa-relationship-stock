# Category & Product Management API

REST API developed with **Spring Boot** to manage a **One-to-Many (1:N)** relationship between **Category** and **Product**.

This project simulates a very common real-world business scenario where a category can contain multiple products, and each product belongs to only one category.

The main focus is to practice **Spring Data JPA relationships**, **query method naming conventions**, **DTOs**, and **service-layer validation**.

---

## 📌 About the Project

This system allows:

- Category registration
- Product registration linked to a category
- Product listing
- Search products by category
- Search products by name
- Combined search by ID and name
- Search products using category name
- Search category by ID
- DTO response for product details

This project was developed as part of **Activity 3 — Market-Oriented Domain Relationship**.

---

## 🛠️ Technologies Used

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

---

## 📂 Project Structure

```bash
src
 ├── controller
 ├── service
 ├── repository
 ├── dto
 ├── entity
 ├── exception
 └── config
```

---

## 📌 Entity Relationship

The system uses a **One-to-Many (1:N)** relationship:

```text
Category (1) ---- (N) Product
```

One category can have multiple products.

Each product belongs to only one category.

---

## 📦 Entities

### Category

```java
@Entity
public class Category {
    private Long id;
    private String name;
}
```

### Product

```java
@Entity
public class Product {
    private Long id;
    private String name;
    private BigDecimal price;

    @ManyToOne
    private Category category;
}
```

---

## 🛠️ Repository Layer

Custom query methods implemented in `ProductRepository`:

```java
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByNameContainingIgnoreCase(String name);

    Optional<Product> findByIdAndName(Long id, String name);

    List<Product> findByCategoryNameContainingIgnoreCase(String categoryName);
}
```

---

## ⚙️ Service Layer Validation

The service layer validates whether the category exists before saving a product.

```java
public Product save(ProductRequestDTO dto) {
    Category category = categoryRepository.findById(dto.getCategoryId())
        .orElseThrow(() -> new ResourceNotFoundException("Category ID not found"));

    Product product = new Product();
    product.setName(dto.getName());
    product.setPrice(dto.getPrice());
    product.setCategory(category);

    return productRepository.save(product);
}
```

---

## 🔌 API Endpoints

### 📁 Categories

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/categories` | Register a new category |
| GET | `/categories/{id}` | Find category by ID |

---

### 📦 Products

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/products` | Register a new product |
| GET | `/products` | List all products |
| GET | `/products/category/{id}` | List products by category ID |
| GET | `/products/search?name=phone` | Search product by name |
| GET | `/products/search?id=1&name=phone` | Search by ID and name |
| GET | `/products/category-name/{name}` | Search by category name |

---

## 📥 Request Example

### Create Category

```json
{
  "name": "Electronics"
}
```

---

### Create Product

```json
{
  "name": "Smartphone",
  "price": 1999.99,
  "categoryId": 1
}
```

---

## 📤 Response Example

```json
{
  "id": 1,
  "name": "Smartphone",
  "price": 1999.99,
  "category": {
    "id": 1,
    "name": "Electronics"
  }
}
```

---

## 🎯 Extra Challenge — Product Response DTO

Response DTO containing:

- Product ID
- Product name
- Product price
- Category name

```java
public class ProductResponseDTO {
    private Long id;
    private String name;
    private BigDecimal price;
    private String categoryName;
}
```

### Example Response DTO

```json
{
  "id": 1,
  "name": "Smartphone",
  "price": 1999.99,
  "categoryName": "Electronics"
}
```

---

## ✅ Implemented Requirements

- [x] Register category
- [x] Register product linked to category
- [x] List all products
- [x] List products by category
- [x] Search product by name
- [x] Search product by ID and name
- [x] Search products by category name
- [x] Search category by ID
- [x] Product response DTO

---

## 🚀 How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/your-username/your-repository.git
```

---

### 2. Navigate to the project folder

```bash
cd category-product-api
```

---

### 3. Run the application

```bash
mvn spring-boot:run
```

---

## 🌐 Base URL

```text
http://localhost:8080
```

---

## 🎯 Project Goals

This project was created to practice:

- Real-world entity relationships
- Spring Data JPA query method conventions
- DTO usage
- REST API development
- Service-layer validation
- Layered architecture best practices

---

## 👨‍💻 Author

Developed by **Daniel**  
Full Stack Developer | Java | Spring Boot | SQL
