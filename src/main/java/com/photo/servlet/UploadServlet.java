package com.photo.servlet;

import com.photo.dao.PhotoDao;
import com.photo.entity.Photo;
import com.photo.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("loginUser");
        if (loginUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String photoName = request.getParameter("photoName");
        Part part = request.getPart("photoFile");
        String originalName = part.getSubmittedFileName();

        // points to src/main/webapp/uploads (published as /uploads)
        String uploadDir = getServletContext().getRealPath("/uploads");
        File uploadFolder = new File(uploadDir);
        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        String ext = originalName.substring(originalName.lastIndexOf("."));
        String saveFileName = UUID.randomUUID() + ext;

        File target = new File(uploadFolder, saveFileName);
        part.write(target.getAbsolutePath());

        Photo photo = new Photo();
        photo.setUid(loginUser.getUid());
        photo.setPhotoName(photoName);
        photo.setPath(saveFileName);

        PhotoDao dao = new PhotoDao();
        dao.addPhoto(photo);

        response.sendRedirect("album.jsp");
    }
}
