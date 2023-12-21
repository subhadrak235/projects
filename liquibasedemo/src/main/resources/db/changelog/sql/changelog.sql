--liquibase formatted sql
--changeset Supraja:1
create table departement(id int, name varchar(20));

--changeset Supraja:15
insert into person(id,name,username,age,password) values(2,'VinodiniK','VinodiniKotha',10,'vinnu');
insert into person(id,name,username,age,password) values(3,'VinodiniKotha','VinodiniK',15,'ASVGH');