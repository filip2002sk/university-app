CREATE TABLE faculties(
    faculty_id INT AUTO_INCREMENT PRIMARY KEY,
    faculty_name VARCHAR(500) NOT NULL
);

CREATE TABLE students(
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(150) NOT NULL,
    date_of_birth DATE,
    place_of_birth VARCHAR(500),
    nationality VARCHAR(125),
    gender VARCHAR(100) NOT NULL,
    email VARCHAR(250) NOT NULL UNIQUE,
    faculty_id INT,
    FOREIGN KEY (faculty_id) REFERENCES faculties (faculty_id)
);