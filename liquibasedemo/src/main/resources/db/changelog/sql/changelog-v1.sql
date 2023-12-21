--liquibase formatted sql

--changeset Supraja:14
insert into person(id,name,username,age,password) values(7,'AK','AAKotha',10,'GHB');
insert into person(id,name,username,age,password) values(8,'AlekyaKotha','AlekyaK',15,'ASVGH');

--changeset Supraja:15
insert into person(id,name,username,age,password) values(5,'VK','VinodiniKotha',20,'vinnu');
insert into person(id,name,username,age,password) values(6,'Vinodini','VinodiniK',25,'ASVGH');



--changeset Supraja:19
CREATE TABLE IF NOT EXISTS users(

   user_id SERIAL PRIMARY KEY,
   email VARCHAR(255) NOT NULL,
   first_name VARCHAR(255),
   last_name VARCHAR(255),
   gender VARCHAR(10),
   phone_number VARCHAR(20),
   user_speciality VARCHAR(50),
   user_location VARCHAR(255)
);

LOAD DATA LOCAL INFILE 'usertable.csv'
INTO TABLE users
FIELDS TERMINATED BY ',' -- Assuming comma-separated values in the file
ENCLOSED BY '"'
IGNORE 0 ROWS
(user_id,email,first_name,last_name,gender,phone_number,user_speciality,user_location);
