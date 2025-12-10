CREATE DATABASE parkingdb;

USE parkingdb;

CREATE TABLE reports (
    id INT AUTO_INCREMENT PRIMARY KEY,
    place_name VARCHAR(150),
    status VARCHAR(50),
    time_reported TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reporter_name VARCHAR(100)
);
