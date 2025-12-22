package ynu.edu.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBUtil {
    private static final ThreadLocal<Connection> TL = new ThreadLocal<>();
    private static final String URL = "jdbc:mysql://localhost:3306/elm?useSSL=false&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASSWORD = "Ncy18225889352";

    public static Connection getConnection() throws Exception {
        Connection conn = TL.get();
        if (conn == null) {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            TL.set(conn);
        }
        return conn;
    }

    public static void beginTransaction() throws Exception {
        Connection conn = getConnection();
        conn.setAutoCommit(false);
    }

    public static void commitTransaction() throws Exception {
        Connection conn = TL.get();
        if (conn != null) {
            conn.commit();
        }
    }

    public static void rollbackTransaction() throws Exception {
        Connection conn = TL.get();
        if (conn != null) {
            conn.rollback();
        }
    }

    public static void close() {
        Connection conn = TL.get();
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            TL.remove();
        }
    }

    public static void close(PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}