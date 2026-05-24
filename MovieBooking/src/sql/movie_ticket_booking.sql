CREATE DATABASE movie_ticket_booking;

USE movie_ticket_booking;

CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100),
    phone VARCHAR(20),
    role VARCHAR(20)
);

CREATE TABLE movies(
    id INT PRIMARY KEY AUTO_INCREMENT,
    movie_name VARCHAR(100),
    genre VARCHAR(50),
    duration VARCHAR(30),
    language VARCHAR(30),
    rating VARCHAR(10),
    release_date DATE,
    price DOUBLE
);

INSERT INTO movies(
movie_name,
genre,
duration,
language,
rating,
release_date,
price
)

VALUES
(
'Leo',
'Action',
'2h 44m',
'Tamil',
'8.5',
'2023-10-19',
200
),

(
'Jawan',
'Action',
'2h 35m',
'Hindi',
'8.7',
'2023-09-07',
180
),

(
'KGF 2',
'Action',
'2h 48m',
'Kannada',
'9.0',
'2022-04-14',
250
);