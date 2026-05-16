# WMS API

Warehouse Management System dengan Java Spring Boot backend, Vue.js frontend dashboard, PostgreSQL, JWT Authentication, role-based access control, dan Swagger/OpenAPI.

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Authentication
- PostgreSQL
- Maven
- Lombok
- Validation
- Swagger/OpenAPI
- Vue.js
- HTML, CSS, JavaScript

## Folder Structure

```text
wms-api/
├── pom.xml
├── README.md
├── src/main/java/com/bytecorener/wmsapi/
│   ├── Config/
│   ├── Controller/
│   ├── DTO/
│   ├── Entity/
│   ├── Enum/
│   ├── Exception/
│   ├── Helper/
│   ├── Repository/
│   ├── Security/
│   ├── Service/
│   ├── ServiceImpl/
│   └── WmsApiApplication.java
├── src/main/resources/application.properties
└── frontend/
    ├── index.html
    ├── package.json
    └── src/
        ├── App.vue
        ├── main.js
        ├── styles.css
        ├── config/
        ├── pages/
        └── services/
```

## Architecture

Backend memakai layered architecture:

- Controller layer: menerima request dan mengembalikan `ApiResponse`.
- Service layer: kontrak bisnis.
- Service Implementation layer: implementasi bisnis dan transaksi stok.
- Repository layer: akses database via Spring Data JPA.
- DTO layer: request dan response API.
- Entity layer: model database.
- Enum layer: role, movement type, adjustment type, status opname.
- Config layer: security, OpenAPI, seed data.
- Security layer: JWT provider, filter, user details service.
- Exception Handling layer: global exception response.
- Helper layer: mapping entity ke DTO.

Frontend memakai Vue.js, Vue Router, plain CSS, dan JavaScript API service.

## Backend Setup

1. Pastikan Java 17, Maven, dan PostgreSQL tersedia.
2. Buat database PostgreSQL bernama `wms_db`.
3. Sesuaikan `src/main/resources/application.properties`.
4. Jalankan Spring Boot dengan Maven.
5. Swagger tersedia di `/swagger-ui.html`.

Default seeded user:

```text
username: admin
password: admin123
role: Admin
```

## Frontend Setup

1. Masuk ke folder `frontend`.
2. Install dependency Node.
3. Jalankan Vite dev server.
4. Frontend default mengarah ke backend `http://localhost:8080/api`.

## Database Configuration

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/wms_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

## JWT Authentication Flow

1. User login ke `POST /api/auth/login`.
2. Backend validasi username dan password.
3. Backend mengembalikan JWT token.
4. Frontend menyimpan token di `localStorage`.
5. Request protected endpoint memakai header:

```text
Authorization: Bearer <token>
```

## Role Access

- Admin: akses penuh user, role, master data, transaksi, dashboard.
- WarehouseManager: akses master warehouse/product/category/supplier/customer dan transaksi stok.
- WarehouseStaff: akses baca master data, dashboard, low stock, movement, dan input stock in/out/transfer.

Enum role backend:

- `ROLE_ADMIN`
- `ROLE_WAREHOUSE_MANAGER`
- `ROLE_WAREHOUSE_STAFF`

## API Endpoint List

- `POST /api/auth/login`
- `GET/POST/PUT/DELETE /api/users`
- `GET/POST/PUT/DELETE /api/roles`
- `GET/POST/PUT/DELETE /api/warehouses`
- `GET/POST/PUT/DELETE /api/products`
- `GET/POST/PUT/DELETE /api/categories`
- `GET/POST/PUT/DELETE /api/suppliers`
- `GET/POST/PUT/DELETE /api/customers`
- `GET/POST/PUT/DELETE /api/stock-ins`
- `GET/POST/PUT/DELETE /api/stock-outs`
- `GET/POST/PUT/DELETE /api/stock-transfers`
- `GET/POST/PUT/DELETE /api/stock-adjustments`
- `GET/POST/PUT/DELETE /api/stock-opnames`
- `GET /api/inventory-movements`
- `GET /api/inventory-movements/product/{productId}`
- `GET /api/low-stock`
- `GET /api/dashboard/summary`

## Frontend Page List

- Login
- Dashboard Summary
- Warehouse Management
- Product Management
- Category Management
- Supplier Management
- Customer Management
- User Management
- Role Management
- Stock In
- Stock Out
- Stock Transfer
- Stock Adjustment
- Stock Opname
- Inventory Movement History
- Low Stock Alert

## Example Request Bodies

Login:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Create warehouse:

```json
{
  "code": "WH-001",
  "name": "Main Warehouse",
  "address": "Jakarta",
  "managerName": "Warehouse Manager",
  "active": true
}
```

Create product:

```json
{
  "sku": "SKU-001",
  "name": "Packing Box",
  "categoryId": 1,
  "warehouseId": 1,
  "quantity": 100,
  "minimumStock": 20,
  "price": 15000
}
```

Stock in:

```json
{
  "productId": 1,
  "warehouseId": 1,
  "supplierId": 1,
  "quantity": 50,
  "transactionDate": "2026-05-17",
  "referenceNumber": "IN-001",
  "notes": "Initial stock"
}
```

Stock out:

```json
{
  "productId": 1,
  "warehouseId": 1,
  "customerId": 1,
  "quantity": 10,
  "transactionDate": "2026-05-17",
  "referenceNumber": "OUT-001",
  "notes": "Customer order"
}
```

Stock transfer:

```json
{
  "productId": 1,
  "fromWarehouseId": 1,
  "toWarehouseId": 2,
  "quantity": 10,
  "transactionDate": "2026-05-17",
  "referenceNumber": "TRF-001",
  "notes": "Transfer to branch"
}
```

Stock adjustment:

```json
{
  "productId": 1,
  "warehouseId": 1,
  "adjustmentType": "INCREASE",
  "quantity": 5,
  "transactionDate": "2026-05-17",
  "reason": "Manual correction"
}
```

Stock opname:

```json
{
  "productId": 1,
  "warehouseId": 1,
  "physicalQuantity": 95,
  "opnameDate": "2026-05-17",
  "notes": "Monthly opname"
}
```

## Future Improvements

- Add pagination, sorting, and search filters.
- Add audit trail per user.
- Add barcode support.
- Add purchase order and sales order modules.
- Add file export for inventory reports.
- Add granular warehouse-level permission.
