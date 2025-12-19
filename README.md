# Sistem Pengelolaan Gudang API

REST API untuk simulasi pengelolaan gudang dengan fitur autentikasi JWT.

## Menjalankan Aplikasi

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

Aplikasi berjalan di `http://localhost:8080`

---

## Akun Default

| Role | Username | Password | Email |
|------|----------|----------|-------|
| ADMIN | `admin` | `admin123` | admin@gudang.com |
| USER | `user` | `user123` | user@gudang.com |

---

## API Endpoints

### 1. Authentication

#### Login
```
POST /api/auth/login
```

**Request Body:**
```json
{
  "username": "user",
  "password": "user123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "username": "user",
  "email": "user@gudang.com",
  "role": "USER"
}
```

**Contoh:**
```bash
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"username":"user","password":"user123"}'
```

---

#### Register
```
POST /api/auth/register
```

**Request Body:**
```json
{
  "username": "newuser",
  "email": "newuser@email.com",
  "password": "password123"
}
```

**Contoh:**
```bash
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d '{"username":"newuser","email":"newuser@email.com","password":"password123"}'
```

---

### 2. Items (Barang)

> Semua endpoint items memerlukan token JWT di header `Authorization: Bearer <token>`

#### List Semua Barang
```
GET /api/items
```
**Akses:** USER, ADMIN

**Contoh:**
```bash
curl http://localhost:8080/api/items -H "Authorization: Bearer TOKEN_ANDA"
```

**Response:**
```json
[
  {
    "id": 1,
    "kodeBarang": "BRG001",
    "namaBarang": "Laptop Asus",
    "stok": 10,
    "satuan": "unit",
    "createdAt": "2025-12-19T18:00:00",
    "updatedAt": "2025-12-19T18:00:00"
  }
]
```

---

#### Detail Barang
```
GET /api/items/{id}
```
**Akses:** USER, ADMIN

**Contoh:**
```bash
curl http://localhost:8080/api/items/1 -H "Authorization: Bearer TOKEN_ANDA"
```

---

#### Tambah Barang Baru
```
POST /api/items
```
**Akses:** ADMIN only

**Request Body:**
```json
{
  "kodeBarang": "BRG006",
  "namaBarang": "Printer HP",
  "stok": 5,
  "satuan": "unit"
}
```

**Contoh:**
```bash
curl -X POST http://localhost:8080/api/items -H "Authorization: Bearer TOKEN_ADMIN" -H "Content-Type: application/json" -d '{"kodeBarang":"BRG006","namaBarang":"Printer HP","stok":5,"satuan":"unit"}'
```

---

#### Update Barang
```
PUT /api/items/{id}
```
**Akses:** ADMIN only

**Request Body:**
```json
{
  "kodeBarang": "BRG006",
  "namaBarang": "Printer HP LaserJet",
  "stok": 10,
  "satuan": "unit"
}
```

**Contoh:**
```bash
curl -X PUT http://localhost:8080/api/items/6 -H "Authorization: Bearer TOKEN_ADMIN" -H "Content-Type: application/json" -d '{"kodeBarang":"BRG006","namaBarang":"Printer HP LaserJet","stok":10,"satuan":"unit"}'
```

---

#### Hapus Barang
```
DELETE /api/items/{id}
```
**Akses:** ADMIN only

**Contoh:**
```bash
curl -X DELETE http://localhost:8080/api/items/6 -H "Authorization: Bearer TOKEN_ADMIN"
```

---

### 3. Transactions (Transaksi Stok)

> Semua endpoint transactions memerlukan token JWT di header `Authorization: Bearer <token>`

#### Barang Masuk
```
POST /api/transactions/masuk
```
**Akses:** USER, ADMIN

**Request Body:**
```json
{
  "itemId": 1,
  "jumlah": 10,
  "keterangan": "Barang masuk dari supplier"
}
```

**Response:**
```json
{
  "id": 1,
  "itemId": 1,
  "kodeBarang": "BRG001",
  "namaBarang": "Laptop Asus",
  "username": "user",
  "tipeTransaksi": "MASUK",
  "jumlah": 10,
  "keterangan": "Barang masuk dari supplier",
  "createdAt": "2025-12-19T18:30:00"
}
```

**Contoh:**
```bash
curl -X POST http://localhost:8080/api/transactions/masuk -H "Authorization: Bearer TOKEN_ANDA" -H "Content-Type: application/json" -d '{"itemId":1,"jumlah":10,"keterangan":"Barang masuk dari supplier"}'
```

---

#### Barang Keluar
```
POST /api/transactions/keluar
```
**Akses:** USER, ADMIN

**Request Body:**
```json
{
  "itemId": 1,
  "jumlah": 5,
  "keterangan": "Barang keluar untuk penjualan"
}
```

**Contoh:**
```bash
curl -X POST http://localhost:8080/api/transactions/keluar -H "Authorization: Bearer TOKEN_ANDA" -H "Content-Type: application/json" -d '{"itemId":1,"jumlah":5,"keterangan":"Barang keluar untuk penjualan"}'
```

> **Catatan:** Jika stok tidak mencukupi, akan mengembalikan error.

---

#### Lihat Transaksi Saya
```
GET /api/transactions/my
```
**Akses:** USER, ADMIN

**Contoh:**
```bash
curl http://localhost:8080/api/transactions/my -H "Authorization: Bearer TOKEN_ANDA"
```

---

#### Lihat Semua Transaksi
```
GET /api/transactions
```
**Akses:** ADMIN only

**Contoh:**
```bash
curl http://localhost:8080/api/transactions -H "Authorization: Bearer TOKEN_ADMIN"
```

---

#### Lihat Transaksi Barang Masuk
```
GET /api/transactions/masuk
```
**Akses:** ADMIN only

**Contoh:**
```bash
curl http://localhost:8080/api/transactions/masuk -H "Authorization: Bearer TOKEN_ADMIN"
```

---

#### Lihat Transaksi Barang Keluar
```
GET /api/transactions/keluar
```
**Akses:** ADMIN only

**Contoh:**
```bash
curl http://localhost:8080/api/transactions/keluar -H "Authorization: Bearer TOKEN_ADMIN"
```

---

## Ringkasan Akses Endpoint

| Endpoint | Method | USER | ADMIN |
|----------|--------|:----:|:-----:|
| `/api/auth/login` | POST | - | - |
| `/api/auth/register` | POST | - | - |
| `/api/items` | GET | Yes | Yes |
| `/api/items/{id}` | GET | Yes | Yes |
| `/api/items` | POST | No | Yes |
| `/api/items/{id}` | PUT | No | Yes |
| `/api/items/{id}` | DELETE | No | Yes |
| `/api/transactions/masuk` | POST | Yes | Yes |
| `/api/transactions/keluar` | POST | Yes | Yes |
| `/api/transactions/my` | GET | Yes | Yes |
| `/api/transactions` | GET | No | Yes |
| `/api/transactions/masuk` | GET | No | Yes |
| `/api/transactions/keluar` | GET | No | Yes |

---

## Error Response

**401 Unauthorized:**
```json
{
  "timestamp": "2025-12-19T18:00:00",
  "status": 401,
  "error": "Unauthorized",
  "message": "Full authentication is required"
}
```

**403 Forbidden:**
```json
{
  "timestamp": "2025-12-19T18:00:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Anda tidak memiliki akses untuk melakukan operasi ini"
}
```

**400 Bad Request:**
```json
{
  "timestamp": "2025-12-19T18:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Stok tidak cukup. Stok tersedia: 5"
}
```

---

## Contoh Alur Penggunaan

### 1. Login sebagai User
```bash
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"username":"user","password":"user123"}'
```

### 2. Simpan token dari response

### 3. Lihat daftar barang
```bash
curl http://localhost:8080/api/items -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

### 4. Lakukan transaksi barang masuk
```bash
curl -X POST http://localhost:8080/api/transactions/masuk -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..." -H "Content-Type: application/json" -d '{"itemId":1,"jumlah":20,"keterangan":"Restok dari supplier"}'
```

### 5. Lihat transaksi saya
```bash
curl http://localhost:8080/api/transactions/my -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```
