

// USE stdb;

// CREATE TABLE students
// (
//     id INT,
//     name VARCHAR(10),
//     city VARCHAR(20),
//     section VARCHAR(20),
//     class VARCHAR(15)
// );
// USE stdb;

// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (1, 'Rishi', 'Indore', 'A', '12');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (2, 'Nikhil', 'Bhopal', 'B', '11');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (3, 'Rahul', 'Delhi', 'A', '10');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (4, 'Aman', 'Mumbai', 'C', '12');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (5, 'Rohit', 'Pune', 'B', '11');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (6, 'pinki', 'Indore', 'A', '10');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (7, 'Karan', 'Jaipur', 'C', '12');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (8, 'dhruve', 'Bhopal', 'B', '10');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (9, 'Ankit', 'Delhi', 'A', '11');
// INSERT INTO students
// (id, name, city, section, class)
// VALUES
// (10, 'rishi', 'Pune', 'C', '12');


// //__________________________________________________//


// USE stdb;
// CREATE TABLE employs
// (
// id INT,
// name VARCHAR(13),
// city VARCHAR(45),
// address VARCHAR(43),
// salary int
// );
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (1, 'Rishi', 'Indore', 'Vijay Nagar', 25000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (2, 'Nikhil', 'Bhopal', 'MP Nagar', 30000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (3, 'Aman', 'Indore', 'Palasia', 28000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (4, 'Rahul', 'Delhi', 'Rohini', 35000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (5, 'Rohit', 'Mumbai', 'Andheri', 40000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (6, 'Vikas', 'Pune', 'bholaram', 32000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (7, 'Sumit', 'Jaipur', 'Malviya Nagar', 27000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (8, 'Karan', 'Bhopal', 'bharbarkua', 38000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (9, 'Mohit', 'Delhi', 'pannanaka', 45000);
// INSERT INTO employs
// (id, name, city, address, salary)
// VALUES
// (10, 'Deepak', 'Indore', 'Rajwada', 29000);


// //_________________________________________________________//


// USE stdb;
// CREATE TABLE product
// (
//     id INT PRIMARY KEY AUTO_INCREMENT,
//     name VARCHAR(48),
//     type VARCHAR(57),
//     price INT,
//     quality INT
// );
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Laptop', 'Electronics', 45000, 10);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Mobile', 'Electronics', 15000, 20);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Keyboard', 'Accessories', 800, 30);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Mouse', 'Accessories', 500, 40);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Monitor', 'Electronics', 12000, 15);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Printer', 'Electronics', 9000, 8);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Table', 'Furniture', 5000, 12);
// INSERT 

// INTO product
// (name, type, price, quality)
// VALUES
// ('Chair', 'Furniture', 2500, 25);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Headphone', 'Accessories', 1200, 18);
// INSERT INTO product
// (name, type, price, quality)
// VALUES
// ('Speaker', 'Electronics', 3000, 14);

//____________________________________________________//

SELECT COUNT(*) FROM employee;

SELECT SUM(salary) FROM employee;

SELECT AVG(salary) FROM employee;

SELECT MAX(salary) FROM employee;

SELECT MIN(salary) FROM employee;

SELECT UPPER(name) FROM employee;

SELECT LOWER(name) FROM employee;

SELECT name, LENGTH(name) FROM employee;

SELECT ROUND(AVG(salary),0) FROM employee;

SELECT DISTINCT department FROM employee;