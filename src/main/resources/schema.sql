CREATE DATABASE IF NOT EXISTS seblak_db;
USE seblak_db;

CREATE TABLE IF NOT EXISTS menu (
    id_menu INT NOT NULL AUTO_INCREMENT,
    nama_menu VARCHAR(255),
    harga_base DOUBLE,
    tersedia BIT(1),
    PRIMARY KEY (id_menu)
);

CREATE TABLE IF NOT EXISTS topping (
    id_topping INT NOT NULL AUTO_INCREMENT,
    nama_topping VARCHAR(255),
    harga DOUBLE,
    tersedia BIT(1),
    PRIMARY KEY (id_topping)
);

CREATE TABLE IF NOT EXISTS pesanan (
    id_pesanan INT NOT NULL AUTO_INCREMENT,
    metode_pengambilan VARCHAR(255),
    ongkir DOUBLE,
    status_pesanan VARCHAR(255),
    total_harga DOUBLE,
    PRIMARY KEY (id_pesanan)
);

CREATE TABLE IF NOT EXISTS detail_pesanan (
    id_detail INT NOT NULL AUTO_INCREMENT,
    id_pesanan INT,
    id_menu INT,
    level_pedas INT,
    jumlah_porsi INT,
    subtotal DOUBLE,
    PRIMARY KEY (id_detail)
);

INSERT INTO menu (nama_menu, harga_base, tersedia) VALUES
('Seblak Original', 10000, 1),
('Seblak Ceker', 12000, 1);

INSERT INTO topping (nama_topping, harga, tersedia) VALUES
('Kerupuk', 2000, 1),
('Sosis', 3000, 1),
('Bakso', 3000, 1),
('Dumpling Keju', 4000, 1),
('Ceker', 4000, 1),
('Telur', 3000, 1);