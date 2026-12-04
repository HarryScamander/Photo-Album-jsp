<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.photo.entity.User" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Upload New Photo</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }
        body {
            background: #7b68ee;
            padding: 30px;
        }
        .container {
            background: white;
            padding: 30px;
            border-radius: 14px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            max-width: 600px;
            margin: 0 auto;
        }
        h2 {
            margin-bottom: 20px;
            color: #222;
        }
        .form-item {
            margin: 15px 0;
        }
        label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            color: #333;
        }
        input[type="text"] {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }
        input[type="file"] {
            width: 100%;
        }
        button {
            background: #6379f0;
            color: white;
            padding: 9px 16px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
        }
        button:hover {
            background: #4f63d8;
        }
        .back-link {
            margin-top: 20px;
            display: inline-block;
            color: white;
            text-decoration: none;
            font-size: 18px;
        }
        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Upload New Photo</h2>
        <form action="upload" method="post" enctype="multipart/form-data">
            <div class="form-item">
                <label>Photo name:</label>
                <input type="text" name="photoName" required>
            </div>
            <div class="form-item">
                <label>Select image:</label>
                <input type="file" name="photoFile" accept="image/*" required>
            </div>
            <button type="submit">Upload</button>
        </form>
    </div>
    <div style="text-align:center; margin-top:20px;">
        <a class="back-link" href="album.jsp">← Back to album</a>
    </div>
</body>
</html>
