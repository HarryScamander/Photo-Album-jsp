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
CREATE DATABASE photoalbumdb;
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
```

## Project Structure
```
PhotoAlbum
├── src
│   └── com
│       └── photo
│           ├── dao        # Database access
│           ├── entity     # User and Photo class
│           ├── servlet    # Login, Upload, Delete, Logout
│           └── util       # DB connection tool
├── WebContent
│   ├── login.jsp
│   ├── register.jsp
│   ├── album.jsp
│   ├── upload.jsp
│   ├── uploads            # saved images
│   └── WEB-INF
└── README.md
```

## How to run
1. Create the database and tables with the SQL above
2. Change your MySQL account information in `DBUtil.java`
3. Put the project on Tomcat 11
4. Start Tomcat
5. Open `http://localhost:8080/PhotoAlbum/login.jsp`

## Note
- Uploaded pictures store in `uploads` folder
- This project uses Tomcat built-in Part API for file upload, no extra upload jar needed
```

Steps:
1. Delete that strange long-named folder on GitHub (the separate wrong folder)
2. Edit your `README.md` and paste this text
3. Commit the change
