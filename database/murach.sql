-- =============================================================
-- Script tạo CSDL PostgreSQL cho bài tập Email List (Murach)
-- Khớp với cấu hình trong:
--   - src/main/webapp/META-INF/context.xml (database: murach)
--   - src/main/java/com/mycompany/baitap1/murach/dao/UserDB.java
-- =============================================================

-- Bước 1: Tạo database (chạy riêng lệnh này trước, sau đó chọn database "murach" để chạy Bước 2)
-- CREATE DATABASE murach WITH ENCODING 'UTF8';

-- Bước 2: Tạo bảng "User" (dùng dấu ngoặc kép vì User là từ khóa trong PostgreSQL)
CREATE TABLE IF NOT EXISTS "User" (
    UserID    SERIAL PRIMARY KEY,
    Email     VARCHAR(255) NOT NULL UNIQUE,
    FirstName VARCHAR(100) NOT NULL,
    LastName  VARCHAR(100) NOT NULL
);

-- Dữ liệu mẫu (tùy chọn)
INSERT INTO "User" (Email, FirstName, LastName) VALUES
    ('jsmith@gmail.com', 'John', 'Smith'),
    ('andi@murach.com', 'Andrea', 'Steelman'),
    ('joelmurach@yahoo.com', 'Joel', 'Murach')
ON CONFLICT (Email) DO NOTHING;

-- Kiểm tra dữ liệu
SELECT * FROM "User";
