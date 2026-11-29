CREATE DATABASE employee_hashmap_db;

USE employee_hashmap_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);

INSERT INTO employees VALUES
(101, 'Rahul', 'CSE', 35000),
(102, 'Priya', 'HR', 40000),
(103, 'Arun', 'CSE', 45000),
(104, 'Sneha', 'Finance', 50000),
(105, 'Kiran', 'HR', 38000);