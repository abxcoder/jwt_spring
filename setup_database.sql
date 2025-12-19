-- Change schema owner
ALTER SCHEMA public OWNER TO java;

-- Create tables
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS items (
    id BIGSERIAL PRIMARY KEY,
    kode_barang VARCHAR(255) NOT NULL UNIQUE,
    nama_barang VARCHAR(255) NOT NULL,
    stok INTEGER NOT NULL DEFAULT 0,
    satuan VARCHAR(255) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS stock_transactions (
    id BIGSERIAL PRIMARY KEY,
    item_id BIGINT NOT NULL REFERENCES items(id),
    user_id BIGINT NOT NULL REFERENCES users(id),
    tipe_transaksi VARCHAR(50) NOT NULL,
    jumlah INTEGER NOT NULL,
    keterangan TEXT,
    created_at TIMESTAMP
);

-- Grant all to java
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO java;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO java;
