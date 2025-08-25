-- database m2_final_project
BEGIN TRANSACTION;

-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************
DROP TABLE IF EXISTS users;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
	user_id SERIAL,
	username varchar(50) NOT NULL UNIQUE,
	password_hash varchar(200) NOT NULL,
	role varchar(50) NOT NULL,
	CONSTRAINT PK_user PRIMARY KEY (user_id)
);
CREATE TABLE destination (
    destination_id SERIAL,
    city VARCHAR(45) NOT NULL,
    country VARCHAR(70) NOT NULL,
    time_departed DATE NOT NULL,
    CONSTRAINT pk_destination PRIMARY KEY(destination_id)
);
CREATE TABLE flight (
    flight_id SERIAL,
    airline VARCHAR(65) NOT NULL,
    set_date DATE NOT NULL,
    departure_time TIME,
    arrival_time TIME,
    coach_price NUMERIC(10,2),
    first_class_price NUMERIC(10,2),
    destination_id INT NOT NULL,
    CONSTRAINT pk_flight PRIMARY KEY(flight_id),
    CONSTRAINT fk_destination_id FOREIGN KEY(destination_id) REFERENCES destination(destination_id)
);
CREATE TABLE vehicle (
    vehicle_id SERIAL,
    type VARCHAR(100) NOT NULL,
    agency VARCHAR(50) NOT NULL,
    number_of_days INT NOT NULL,
    daily_rate NUMERIC(10,2),
    destination_id INT NOT NULL,
    CONSTRAINT pk_vehicle PRIMARY KEY(vehicle_id),
    CONSTRAINT fk_destination_vehicle FOREIGN KEY(destination_id) REFERENCES destination(destination_id)
);
CREATE TABLE hotel (
    hotel_id SERIAL,
    name VARCHAR(150),
    address VARCHAR(150),
    nightly_rate NUMERIC(10,2),
    nights_stayed INT NOT NULL,
    destination_id INT NOT NULL,
    CONSTRAINT pk_hotel PRIMARY KEY(hotel_id),
    CONSTRAINT fk_destination_hotel FOREIGN KEY(destination_id) REFERENCES destination(destination_id)
);

COMMIT TRANSACTION;
