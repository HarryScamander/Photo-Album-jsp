<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.photo.entity.Photo" %>
<%@ page import="com.photo.dao.PhotoDao" %>
<%@ page import="com.photo.entity.User" %>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    if(loginUser == null){
        response.sendRedirect("login.jsp");
        return;
    }
    PhotoDao photoDao = new PhotoDao();
    List<Photo> photoList = photoDao.getPhotoByUserId(loginUser.getUid());
%>
<html>
<head>
    <title>My Photo Album</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }
        body {
            background: #7b68ee;
            padding: 20px;
        }
        .header-area {
            margin-bottom: 25px;
        }
        h2 {
            color: white;
            font-size: 32px;
            margin-bottom:12px;
        }
        .link-group a{
            color:white;
            font-size:18px;
            margin-right:16px;
            text-decoration: none;
        }
        .link-group a:hover{
            text-decoration: underline;
        }
        h3 {
            color: white;
            margin: 25px 0 15px;
            font-size:24px;
        }
        .photo-wrap {
            display: flex;
            gap: 18px;
            flex-wrap: wrap;
        }
        .photo-card {
            background: white;
            padding: 12px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            width: 200px;
        }
        .photo-card img {
            width: 100%;
            height: 160px;
            object-fit: cover;
            border-radius: 8px;
            cursor: pointer;
        }
        .photo-name {
            margin: 8px 0;
            color: #333;
            font-size:18px;
        }
        .del-btn {
            background: #e74c3c;
            color: white;
            text-decoration: none;
            padding: 6px 10px;
            border-radius: 5px;
            display: inline-block;
            font-size:14px;
        }
        /* big popup modal */
        .modal {
            display: none;
            position: fixed;
            z-index: 9999;
            left:0;
            top:0;
            width:100%;
            height:100%;
            background: rgba(0,0,0,0.9);
            align-items:center;
            justify-content:center;
        }
        .modal img {
            max-width: 95%;
            max-height: 95%;
        }
        .close-modal {
            position:absolute;
            top:20px;
            right:30px;
            color:white;
            font-size:36px;
            cursor:pointer;
        }
    </style>
</head>
<body>
    <div class="header-area">
        <h2>Welcome <%= loginUser.getUsername() %></h2>
        <div class="link-group">
            <a href="upload.jsp">Upload New Photo</a>
            <a href="logout">Logout</a>
        </div>
    </div>

    <h3>Your Photos</h3>
    <div class="photo-wrap">
        <% for(Photo p : photoList) { %>
        <div class="photo-card">
            <img src="<%= request.getContextPath() %>/uploads/<%= p.getPath() %>"
                 alt="<%= p.getPhotoName() %>"
                 onclick="openBig('<%= request.getContextPath() %>/uploads/<%= p.getPath() %>')">
            <div class="photo-name"><%= p.getPhotoName() %></div>
            <a class="del-btn" href="deletePhoto?pid=<%= p.getPid() %>">Delete</a>
        </div>
        <% } %>
    </div>

    <div class="modal" id="imgModal" onclick="closeBig()">
        <span class="close-modal">&times;</span>
        <img id="bigImg" onclick="event.stopPropagation()">
    </div>

    <script>
        function openBig(src){
            document.getElementById("bigImg").src = src;
            document.getElementById("imgModal").style.display = "flex";
        }
        function closeBig(){
            document.getElementById("imgModal").style.display = "none";
        }
    </script>
</body>
</html>
