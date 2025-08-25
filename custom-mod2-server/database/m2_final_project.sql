-- database m2_final_project
BEGIN TRANSACTION;

-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************
DROP TABLE IF EXISTS users CASCADE;
DROP TABLE IF EXISTS flight CASCADE;
DROP TABLE IF EXISTS vehicle CASCADE;
DROP TABLE IF EXISTS hotel CASCADE;
DROP TABLE IF EXISTS destination CASCADE;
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
    CONSTRAINT pk_destination PRIMARY KEY(destination_id)
);
CREATE TABLE flight (
    flight_id SERIAL,
    airline VARCHAR(65) NOT NULL,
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
    destination_id INT NOT NULL,
    CONSTRAINT pk_hotel PRIMARY KEY(hotel_id),
    CONSTRAINT fk_destination_hotel FOREIGN KEY(destination_id) REFERENCES destination(destination_id)
);

-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************

-- Users
-- Password for all users is password
INSERT INTO
    users (username, password_hash, role)
VALUES
    ('user', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER'),
    ('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN');

INSERT INTO
destination (city, country)
VALUES
    ('Paris', 'France'),
    ('Tokyo', 'Japan'),
    ('New York', 'USA'),
    ('Mexico City', 'Mexico'),
    ('Rome', 'Italy'),
    ('London', 'UK'),
    ('Amsterdam', 'Netherlands'),
    ('Madrid', 'Spain'),
    ('Sydney', 'Australia');

INSERT INTO
flight (airline, departure_time, arrival_time, coach_price, first_class_price, destination_id)
VALUES
    ('Alaska', '08:35', '15:45', 315.00, 550.00, 1),
    ('Alaska', '04:05', '10:05', 205.00, 442.00, 1),
    ('Alaska', '11:00', '18:15', 300.00, 600.00, 1),
    ('Delta', '10:00', '20:15', 400.00, 750.00, 2),
    ('Delta', '08:00', '11:20', 210.00, 615.00, 2),
    ('Delta', '07:10', '12:15', 310.00, 580.00, 2),
    ('Delta', '06:45', '09:15', 610.00, 790.00, 2),
    ('United', '04:15', '08:40', 220.00, 490.00, 3),
    ('United', '11:45', '13:45', 250.00, 500.00, 3),
    ('American', '07:00', '11:30', 265.00, 810.00, 4),
    ('American', '06:20', '10:11', 310.00, 620.00, 4),
    ('American', '04:33', '08:00', 442.00, 890.00, 4),
    ('JetBlue', '12:20', '15:26', 315.00, 600.00, 5),
    ('JetBlue', '14:50', '18:00', 205.00, 500.00, 5),
    ('JetBlue', '09:10', '12:45', 280.00, 410.00, 5),
    ('JetBlue', '12:00', '15:11', 310.00, 550.00, 5),
    ('JetBlue', '16:20', '18:58', 420.00, 680.00, 5),
    ('JetBlue', '01:55', '04:45', 405.00, 670.00, 5),
    ('Spirit', '03:33', '05:28', 220.00, 480.00, 6),
    ('Spirit', '10:00', '14:00', 360.00, 559.00, 6),
    ('Spirit', '15:40', '18:22', 190.00, 447.00, 6),
    ('Spirit', '05:20', '07:18', 480.00, 629.00, 6),
    ('Spirit', '07:20', '10:00', 430.00, 723.00, 6),
    ('Spirit', '14:00', '15:55', 320.00, 400.00, 6),
    ('Spirit', '10:15', '14:30', 623.00, 820.00, 6),
    ('Hawaiian', '16:35', '19:44', 589.00, 755.00, 7),
    ('Hawaiian', '11:05', '14:12', 760.00, 990.00, 7),
    ('Hawaiian', '14:15', '18:00', 645.00, 860.00, 7),
    ('Air Canada', '11:55', '14:25', 585.00, 760.00, 8),
    ('Air Canada', '04:35', '07:35', 710.00, 930.00, 8),
    ('Frontier', '17:00', '21:15', 430.00, 765.00, 9),
    ('Frontier', '12:15', '14:55', 515.00, 689.00, 9),
    ('Frontier', '07:44', '10:15', 690.00, 900.00, 9);

INSERT INTO
vehicle (type, agency, daily_rate, destination_id)
VALUES
    ('Sedan', 'Hertz', 39.99, 1),
    ('SUV', 'Enterprise', 24.99, 2),
    ('Convertible', 'Avis', 31.99, 3),
    ('Truck', 'Budget', 45.99, 4),
    ('Minivan', 'Sixt', 34.99, 5),
    ('Coupe', 'Hertz', 28.99, 6),
    ('Wagon', 'Enterprise', 19.99, 7),
    ('Hatchback', 'Avis', 41.99, 8),
    ('Crossover', 'Budget', 26.99, 9);

INSERT INTO
hotel (name, address, nightly_rate, destination_id)
VALUES
    ('Best Western', '202 Skyline Rd', 99.99, 1),
    ('Holiday Inn', '1789 Riverside Drive', 102.98, 2),
    ('Hampton Inn', '1486 City Center Blvd', 89.99, 3),
    ('Fairfield', '1682 Downtown Street', 120.99, 4),
    ('TownePlace', '461 2nd Broadway', 74.99, 5),
    ('Mandarin', '147 6th Sunset Blvd', 78.99, 6),
    ('Bel-Air', '4100 Presidential Boulevard', 93.99, 7),
    ('Rosewood', '1001 Intrepid Avenue', 115.99, 8),
    ('Four Seasons', '201 S Christopher Columbus Blvd', 94.99, 9);


COMMIT TRANSACTION;
