CREATE DATABASE IF NOT EXISTS db_minimarket;
USE db_minimarket;

-- Tabel Barang
CREATE TABLE IF NOT EXISTS barang (
    id_barang VARCHAR(10) PRIMARY KEY,
    nama_barang VARCHAR(100),
    harga DECIMAL(10,2),
    stok INT
);

-- Tabel Transaksi
CREATE TABLE IF NOT EXISTS transaksi (
    id_transaksi INT AUTO_INCREMENT PRIMARY KEY,
    kode_transaksi VARCHAR(10) UNIQUE,
    tanggal DATETIME DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10,2),
    diskon DECIMAL(10,2),
    total_bayar DECIMAL(10,2),
    metode_pembayaran VARCHAR(20),
    status_member VARCHAR(10)
);

-- Tabel Detail Transaksi
CREATE TABLE IF NOT EXISTS detail_transaksi (
    id_detail INT AUTO_INCREMENT PRIMARY KEY,
    id_transaksi INT,
    id_barang VARCHAR(10),
    jumlah INT,
    harga DECIMAL(10,2),
    FOREIGN KEY (id_transaksi) REFERENCES transaksi(id_transaksi),
    FOREIGN KEY (id_barang) REFERENCES barang(id_barang)
);

-- Data contoh sesuai output
INSERT INTO barang (id_barang, nama_barang, harga, stok)
VALUES ('BRG001', 'Aqua 600ml', 3000, 50)
ON DUPLICATE KEY UPDATE nama_barang = VALUES(nama_barang);
