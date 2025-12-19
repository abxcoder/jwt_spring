# JWT Spring Backend

Backend REST API untuk sistem manajemen gudang dengan autentikasi JWT menggunakan Spring Boot.

## Proses Pembuatan

### 1. Inisialisasi Project

```bash
# Buat project Spring Boot menggunakan Spring Initializr
# https://start.spring.io/ dengan konfigurasi:
# - Project: Maven
# - Language: Java
# - Spring Boot: 4.0.1
# - Packaging: Jar
# - Java: 21

# Dependencies yang diperlukan:
# - Spring Web
# - Spring Security
# - Spring Data JPA
# - PostgreSQL Driver
# - Validation
# - Lombok
```

### 2. Tambah Dependency JWT (pom.xml)

```xml
<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.11.5</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.11.5</version>
    <scope>runtime</scope>
</dependency>
```

### 3. Struktur Folder

```
jwt_spring/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java      # Konfigurasi Spring Security & CORS
│   │   │   │   └── DataSeeder.java          # Seed data awal (admin, user, items)
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java      # Endpoint login & register
│   │   │   │   ├── ItemController.java      # CRUD barang
│   │   │   │   ├── StockTransactionController.java  # Transaksi stok
│   │   │   │   └── TestController.java      # Endpoint test
│   │   │   ├── dto/
│   │   │   │   ├── AuthRequest.java         # Request login
│   │   │   │   ├── AuthResponse.java        # Response dengan token
│   │   │   │   ├── RegisterRequest.java     # Request register
│   │   │   │   ├── ItemRequest.java         # Request CRUD item
│   │   │   │   ├── ItemResponse.java        # Response item
│   │   │   │   ├── StockTransactionRequest.java   # Request transaksi
│   │   │   │   └── StockTransactionResponse.java  # Response transaksi
│   │   │   ├── entity/
│   │   │   │   ├── User.java                # Entity user
│   │   │   │   ├── Item.java                # Entity barang
│   │   │   │   ├── StockTransaction.java    # Entity transaksi
│   │   │   │   ├── Role.java                # Enum role (USER, ADMIN)
│   │   │   │   └── TransactionType.java     # Enum tipe (MASUK, KELUAR)
│   │   │   ├── filter/
│   │   │   │   └── JwtAuthenticationFilter.java  # Filter JWT
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── ItemRepository.java
│   │   │   │   └── StockTransactionRepository.java
│   │   │   ├── service/
│   │   │   │   ├── AuthService.java         # Logic autentikasi
│   │   │   │   ├── ItemService.java         # Logic CRUD item
│   │   │   │   ├── StockTransactionService.java  # Logic transaksi
│   │   │   │   └── CustomUserDetailsService.java
│   │   │   ├── util/
│   │   │   │   └── JwtUtil.java             # Generate & validate token
│   │   │   └── DemoApplication.java         # Main class
│   │   └── resources/
│   │       ├── application.properties       # Konfigurasi utama
│   │       └── application-local.properties # Konfigurasi lokal
│   └── test/
├── pom.xml
└── README.md
```

### 4. Menjalankan Aplikasi

```bash
# Development mode
./mvnw spring-boot:run

# Atau dengan profile local
./mvnw spring-boot:run -Dspring-boot.run.profiles=local

# Build JAR
./mvnw clean package

# Jalankan JAR
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Aplikasi berjalan di `http://localhost:8080`

## Konfigurasi

### application.properties

```properties
# Server
server.port=${SERVER_PORT:8080}

# Database PostgreSQL
spring.datasource.url=jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:jwt_demo}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:password}

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT
jwt.secret=${JWT_SECRET:defaultSecretKey12345678901234567890123456789012}
jwt.expiration=${JWT_EXPIRATION:86400000}  # 24 jam dalam ms
```

### application-local.properties

```properties
# Override untuk development lokal
spring.datasource.username=java
spring.datasource.password=123123
spring.datasource.url=jdbc:postgresql://localhost:5432/jwt_demo
```

### Environment Variables

| Variable | Default | Deskripsi |
|----------|---------|-----------|
| SERVER_PORT | 8080 | Port server |
| DB_HOST | localhost | Host database |
| DB_PORT | 5432 | Port database |
| DB_NAME | jwt_demo | Nama database |
| DB_USERNAME | postgres | Username database |
| DB_PASSWORD | password | Password database |
| JWT_SECRET | defaultSecretKey... | Secret key JWT |
| JWT_EXPIRATION | 86400000 | Masa berlaku token (ms) |

## Fitur Aplikasi

### 1. Autentikasi JWT
- Login dengan username & password
- Registrasi user baru (role: USER)
- Token JWT dengan expiry 24 jam
- Stateless authentication

### 2. Manajemen Barang
- Lihat daftar barang (USER, ADMIN)
- Tambah barang baru (ADMIN)
- Edit barang (ADMIN)
- Hapus barang (ADMIN)

### 3. Transaksi Stok
- Barang masuk - menambah stok
- Barang keluar - mengurangi stok (dengan validasi)
- Riwayat transaksi per user
- Filter transaksi (ADMIN)

### 4. Role-Based Access Control
- USER: akses terbatas
- ADMIN: akses penuh

## API Endpoints

### Base URL
```
http://localhost:8080/api
```

### Authentication

| Method | Endpoint | Deskripsi | Auth |
|--------|----------|-----------|------|
| POST | `/auth/login` | Login user | No |
| POST | `/auth/register` | Registrasi user baru | No |

#### Login Request
```json
POST /api/auth/login
{
  "username": "admin",
  "password": "admin123"
}
```

#### Login Response
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "username": "admin",
  "email": "admin@gudang.com",
  "role": "ADMIN"
}
```

#### Register Request
```json
POST /api/auth/register
{
  "username": "newuser",
  "email": "newuser@example.com",
  "password": "password123"
}
```

### Items (Barang)

| Method | Endpoint | Deskripsi | Auth | Role |
|--------|----------|-----------|------|------|
| GET | `/items` | Lihat semua barang | Yes | USER, ADMIN |
| GET | `/items/{id}` | Lihat detail barang | Yes | USER, ADMIN |
| POST | `/items` | Tambah barang baru | Yes | ADMIN |
| PUT | `/items/{id}` | Update barang | Yes | ADMIN |
| DELETE | `/items/{id}` | Hapus barang | Yes | ADMIN |

#### Item Request Body
```json
{
  "kodeBarang": "BRG001",
  "namaBarang": "Laptop Asus",
  "stok": 10,
  "satuan": "unit"
}
```

#### Item Response
```json
{
  "id": 1,
  "kodeBarang": "BRG001",
  "namaBarang": "Laptop Asus",
  "stok": 10,
  "satuan": "unit",
  "createdAt": "2025-12-20T05:00:00",
  "updatedAt": "2025-12-20T05:00:00"
}
```

### Transactions (Transaksi)

| Method | Endpoint | Deskripsi | Auth | Role |
|--------|----------|-----------|------|------|
| POST | `/transactions/masuk` | Barang masuk | Yes | USER, ADMIN |
| POST | `/transactions/keluar` | Barang keluar | Yes | USER, ADMIN |
| GET | `/transactions` | Semua transaksi | Yes | ADMIN |
| GET | `/transactions/my` | Transaksi saya | Yes | USER, ADMIN |
| GET | `/transactions/masuk` | Transaksi masuk | Yes | ADMIN |
| GET | `/transactions/keluar` | Transaksi keluar | Yes | ADMIN |

#### Transaction Request Body
```json
{
  "itemId": 1,
  "jumlah": 5,
  "keterangan": "Pembelian dari supplier"
}
```

#### Transaction Response
```json
{
  "id": 1,
  "itemId": 1,
  "kodeBarang": "BRG001",
  "namaBarang": "Laptop Asus",
  "username": "admin",
  "tipeTransaksi": "MASUK",
  "jumlah": 5,
  "keterangan": "Pembelian dari supplier",
  "createdAt": "2025-12-20T05:30:00"
}
```

### Test Endpoints

| Method | Endpoint | Deskripsi | Auth | Role |
|--------|----------|-----------|------|------|
| GET | `/public/hello` | Endpoint publik | No | - |
| GET | `/protected/hello` | Endpoint protected | Yes | USER, ADMIN |
| GET | `/admin/hello` | Endpoint admin | Yes | ADMIN |

## Contoh Penggunaan dengan cURL

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### Get Items (dengan token)
```bash
curl http://localhost:8080/api/items \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

### Create Item (Admin only)
```bash
curl -X POST http://localhost:8080/api/items \
  -H "Authorization: Bearer TOKEN_ADMIN" \
  -H "Content-Type: application/json" \
  -d '{"kodeBarang":"BRG006","namaBarang":"Printer HP","stok":5,"satuan":"unit"}'
```

### Transaksi Barang Masuk
```bash
curl -X POST http://localhost:8080/api/transactions/masuk \
  -H "Authorization: Bearer TOKEN_ANDA" \
  -H "Content-Type: application/json" \
  -d '{"itemId":1,"jumlah":10,"keterangan":"Restok dari supplier"}'
```

## Demo Credentials

| Role | Username | Password | Email |
|------|----------|----------|-------|
| ADMIN | admin | admin123 | admin@gudang.com |
| USER | user | user123 | user@gudang.com |

## Role-Based Access Control

### USER
- Lihat daftar barang
- Lihat detail barang
- Transaksi barang masuk
- Transaksi barang keluar
- Lihat transaksi sendiri

### ADMIN
- Semua akses USER
- Tambah/Edit/Hapus barang
- Lihat semua transaksi
- Filter transaksi berdasarkan tipe

## Tech Stack

- **Java** 21 - Programming language
- **Spring Boot** 4.0.1 - Framework
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Database ORM
- **PostgreSQL** - Database
- **JWT (jjwt)** 0.11.5 - Token authentication
- **Lombok** - Reduce boilerplate code
- **Maven** - Build tool

## Error Responses

### 401 Unauthorized
```json
{
  "timestamp": "2025-12-20T05:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required"
}
```

### 403 Forbidden
```json
{
  "timestamp": "2025-12-20T05:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Anda tidak memiliki akses untuk melakukan operasi ini"
}
```

### 400 Bad Request
```json
{
  "timestamp": "2025-12-20T05:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Stok tidak cukup. Stok tersedia: 5"
}
```

## Troubleshooting

### Database Connection Failed
Pastikan PostgreSQL berjalan dan database `jwt_demo` sudah dibuat:
```bash
sudo -u postgres createdb jwt_demo
```

### CORS Error
CORS sudah dikonfigurasi untuk mengizinkan request dari `http://localhost:3000` (frontend React).

### Token Invalid/Expired
Token JWT berlaku 24 jam. Jika expired, silakan login ulang untuk mendapatkan token baru.

### Port Already in Use
Ubah port di `application.properties` atau gunakan environment variable:
```bash
SERVER_PORT=8081 ./mvnw spring-boot:run
```

## Scripts

```bash
# Start development server
./mvnw spring-boot:run

# Build JAR
./mvnw clean package

# Run tests
./mvnw test

# Skip tests saat build
./mvnw clean package -DskipTests
```

## License

MIT
