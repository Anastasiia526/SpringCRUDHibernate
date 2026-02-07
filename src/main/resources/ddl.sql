CREATE DATABASE flowers;
USE flowers;

CREATE TABLE homeFlowers(
id INT AUTO_INCREMENT NOT NULL PRIMARY KEY,
name varchar(50),
latin_name varchar(50),
type varchar(20),
room varchar(20),
health_status varchar(15)
);

INSERT INTO homeFlowers (name, latin_name, type, room, health_status) VALUES ('Ficus Benjamina', 'Ficus Benjamina', 'indoor', 'living room', 'healthy');
INSERT INTO homeFlowers (name, latin_name, type, room, health_status) VALUES ('Snake Plant', 'Sansevieria trifasciata', 'succulent', 'bedroom', 'healthy');
INSERT INTO homeFlowers (name, latin_name, type, room, health_status) VALUES ('Monstera', 'Monstera deliciosa', 'indoor', 'living room', 'needs care');


SELECT * FROM homeFlowers;
