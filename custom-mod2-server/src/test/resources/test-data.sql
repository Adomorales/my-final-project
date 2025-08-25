BEGIN TRANSACTION;

-- Users
INSERT INTO users (username, password_hash, role) VALUES ('user1','user1','ROLE_USER');
INSERT INTO users (username, password_hash, role) VALUES ('user2','user2','ROLE_USER');
INSERT INTO users (username, password_hash, role) VALUES ('user3','user3','ROLE_USER');

INSERT INTO
destination (city, country, time_departed)
VALUES
    ('Paris', 'France', '2025-05-10'),
    ('Tokyo', 'Japan', '2022-06-15'),
    ('New York', 'USA', '2024-07-01'),
    ('Mexico City', 'Mexico', '2025-01-23'),
    ('Rome', 'Italy', '2025-07-11'),
    ('London', 'UK', '2020-09-30'),
    ('Amsterdam', 'Netherlands', '2020-12-23'),
    ('Madrid', 'Spain', '2019-05-10'),
    ('Sydney', 'Australia', '2024-08-01');

INSERT INTO
flight (airline, set_date, departure_time, arrival_time, coach_price, first_class_price, destination_id)
VALUES
    ('Alaska', '2025-05-09', '08:35', '15:45', 315.00, 550.00, 1),
    ('Alaska', '2025-08-20', '04:05', '10:05', 205.00, 442.00, 1),
    ('Alaska', '2025-09-11', '11:00', '18:15', 300.00, 600.00, 1),
    ('Delta', '2025-07-14', '10:00', '20:15', 400.00, 750.00, 2),
    ('Delta', '2025-09-25', '08:00', '11:20', 210.00, 615.00, 2),
    ('Delta', '2025-01-30', '07:10', '12:15', 310.00, 580.00, 2),
    ('Delta', '2025-04-16', '06:45', '09:15', 610.00, 790.00, 2),
    ('United', '2025-02-21', '04:15', '08:40', 220.00, 490.00, 3),
    ('United', '2025-02-24', '11:45', '13:45', 250.00, 500.00, 3),
    ('American', '2025-08-28', '07:00', '11:30', 265.00, 810.00, 4),
    ('American', '2025-06-17', '06:20', '10:11', 310.00, 620.00, 4),
    ('American', '2025-05-01', '04:33', '08:00', 442.00, 890.00, 4),
    ('JetBlue', '2025-03-21', '12:20', '15:26', 315.00, 600.00, 5),
    ('JetBlue', '2025-09-27', '14:50', '18:00', 205.00, 500.00, 5),
    ('JetBlue', '2025-10-01', '09:10', '12:45', 280.00, 410.00, 5),
    ('JetBlue', '2025-01-07', '12:00', '15:11', 310.00, 550.00, 5),
    ('JetBlue', '2025-04-09', '16:20', '18:58', 420.00, 680.00, 5),
    ('JetBlue', '2025-11-25', '01:55', '04:45', 405.00, 670.00, 5),
    ('Spirit', '2025-12-10', '03:33', '05:28', 220.00, 480.00, 6),
    ('Spirit', '2025-05-09', '10:00', '14:00', 360.00, 559.00, 6),
    ('Spirit', '2025-02-18', '15:40', '18:22', 190.00, 447.00, 6),
    ('Spirit', '2025-08-19', '05:20', '07:18', 480.00, 629.00, 6),
    ('Spirit', '2025-07-23', '07:20', '10:00', 430.00, 723.00, 6),
    ('Spirit', '2025-04-30', '14:00', '15:55', 320.00, 400.00, 6),
    ('Spirit', '2025-06-16', '10:15', '14:30', 623.00, 820.00, 6),
    ('Hawaiian', '2025-08-10', '16:35', '19:44', 589.00, 755.00, 7),
    ('Hawaiian', '2025-04-12', '11:05', '14:12', 760.00, 990.00, 7),
    ('Hawaiian', '2025-07-01', '14:15', '18:00', 645.00, 860.00, 7),
    ('Air Canada', '2025-07-22', '11:55', '14:25', 585.00, 760.00, 8),
    ('Air Canada', '2025-08-27', '04:35', '07:35', 710.00, 930.00, 8),
    ('Frontier', '2025-10-31', '17:00', '21:15', 430.00, 765.00, 9),
    ('Frontier', '2025-07-10', '12:15', '14:55', 515.00, 689.00, 9),
    ('Frontier', '2025-01-09', '07:44', '10:15', 690.00, 900.00, 9);

INSERT INTO
vehicle (type, agency, number_of_days, daily_rate, destination_id)
VALUES
    ('Sedan', 'Hertz', 5, 95.99, 1),
    ('SUV', 'Enterprise', 3, 51.99, 2),
    ('Convertible', 'Avis', 4, 51.99, 3),
    ('Truck', 'Budget', 7, 89.99, 4),
    ('Minivan', 'Sixt', 3, 32.99, 5),
    ('Coupe', 'Hertz', 3, 69.99, 6),
    ('Wagon', 'Enterprise', 6, 50.99, 7),
    ('Hatchback', 'Avis', 4, 42.99, 8),
    ('Crossover', 'Budget', 6, 71.99, 9);

INSERT INTO
hotel (name, address, nightly_rate, nights_stayed, destination_id)
VALUES
    ('Best Western', '202 Skyline Rd, Paris', 301.99, 3, 1),
    ('Holiday Inn', '1789 Riverside Dr, Tokyo', 369.99, 2, 2),
    ('Hampton Inn', '1486 City Center Blvd, New York', 357.99, 2, 3),
    ('Fairfield', '1682 Downtown Street, Mexico', 256.99, 4, 4),
    ('TownePlace', '461 2nd Broadway, Italy', 384.99, 2, 5),
    ('Mandarin', '147 6th Sunset Blvd, United Kingdom', 372.99, 5, 6),
    ('Bel-Air', '4100 Presidential Boulevard, Netherlands', 189.99, 5, 7),
    ('Rosewood', '1001 Intrepid Avenue, Spain', 233.99, 3, 8),
    ('Four Seasons', '201 S Christopher Columbus Blvd, Australia', 271.99, 3, 9);

COMMIT TRANSACTION;

