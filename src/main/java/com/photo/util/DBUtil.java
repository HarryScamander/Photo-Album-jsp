package com.photo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtil {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/photoalbumdb?useSSL=false&serverTimezone=Asia/Shanghai";
    private static final String USER = "root";
    private static final String PWD = "Vichet123";

    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection(){
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL,USER,PWD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    // ---- add this one, so DBUtil.close(conn) works ----
    public static void close(Connection conn){
        if(conn != null){
            try{conn.close();}catch(SQLException e){}
        }
    }
    public static void close(Connection conn, PreparedStatement pstmt){
        if(pstmt != null){try{pstmt.close();}catch(SQLException e){}}
        close(conn);
    }
    public static void close(Connection conn, PreparedStatement pstmt, ResultSet rs){
        if(rs != null){try{rs.close();}catch(SQLException e){}}
        close(conn,pstmt);
    }
}
