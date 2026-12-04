# Photo Album JSP Project
This is a simple web photo album built with **JSP + Servlet + JDBC + MySQL**, running on Tomcat 11.

## Features
- User register
- User login / logout
- Upload image
- Show all your uploaded photos
- Delete photo

## Tech Stack
- Java Servlet & JSP
- MySQL database
- JDBC
- Tomcat 11
- HTML + CSS

## Database Setup
Run this SQL in your MySQL:
```sql
CREATE DATABASE photoalbum;
USE photoalbum;

CREATE TABLE `user` (
  uid INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(50) NOT NULL
);

CREATE TABLE photo (
  pid INT PRIMARY KEY AUTO_INCREMENT,
  uid INT NOT NULL,
  photoName VARCHAR(100),
  path VARCHAR(200),
  FOREIGN KEY (uid) REFERENCES `user`(uid)
);
