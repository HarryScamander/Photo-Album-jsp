package com.photo.dao;

import com.photo.entity.Photo;
import com.photo.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PhotoDao {
    public List<Photo> getPhotoByUserId(int uid) {
        List<Photo> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "select * from photo where uid = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, uid);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Photo photo = new Photo();
                photo.setPid(rs.getInt("pid"));
                photo.setUid(rs.getInt("uid"));
                photo.setPhotoName(rs.getString("photo_name"));
                photo.setPath(rs.getString("save_name"));
                list.add(photo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return list;
    }

    public Photo getPhotoById(int pid) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Photo photo = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "select * from photo where pid = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, pid);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                photo = new Photo();
                photo.setPid(rs.getInt("pid"));
                photo.setUid(rs.getInt("uid"));
                photo.setPhotoName(rs.getString("photo_name"));
                photo.setPath(rs.getString("save_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt, rs);
        }
        return photo;
    }

    public int addPhoto(Photo photo) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        int res = 0;
        try {
            conn = DBUtil.getConnection();
            String sql = "insert into photo(uid,photo_name,save_name) values (?,?,?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, photo.getUid());
            pstmt.setString(2, photo.getPhotoName());
            pstmt.setString(3, photo.getPath());
            res = pstmt.executeUpdate();
            System.out.println("addPhoto success, rows: " + res);
        } catch (Exception e) {
            System.out.println("addPhoto ERROR:");
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return res;
    }

    public int deletePhoto(int pid) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        int res = 0;
        try {
            conn = DBUtil.getConnection();
            String sql = "delete from photo where pid=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, pid);
            res = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, pstmt);
        }
        return res;
    }
}
