-- liquibase formatted sql
-- changeset author:init

CREATE TABLE hotels (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        description TEXT,
                        brand VARCHAR(100),
                        house_number VARCHAR(50),
                        street VARCHAR(255),
                        city VARCHAR(100),
                        country VARCHAR(100),
                        post_code VARCHAR(20),
                        phone VARCHAR(50),
                        email VARCHAR(100),
                        check_in VARCHAR(10),
                        check_out VARCHAR(10)
);

CREATE TABLE hotel_amenities (
                                 hotel_id BIGINT NOT NULL,
                                 amenity VARCHAR(100) NOT NULL,
                                 FOREIGN KEY (hotel_id) REFERENCES hotels(id) ON DELETE CASCADE
);