package ynu.edu.dao.impl;

import ynu.edu.dao.IUserDao;
import ynu.edu.entity.User;
import ynu.edu.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDaoImpl implements IUserDao {

    @Override
    public User getUserByIdByPass(String userId, String password) throws Exception {
        User user = null;
        String sql = "SELECT * FROM user WHERE userId = ? AND password = ? AND delTag = 1";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userId);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUserId(rs.getString("userId"));
                user.setPassword(rs.getString("password"));
                user.setUserName(rs.getString("userName"));
                user.setUserSex(rs.getInt("userSex"));
                user.setUserImg(rs.getString("userImg"));
                user.setDelTag(rs.getInt("delTag"));
            }
        } finally {
            DBUtil.close(pstmt, rs);
        }

        return user;
    }

    @Override
    public int getUserById(String userId) throws Exception {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM user WHERE userId = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }
        } finally {
            DBUtil.close(pstmt, rs);
        }

        return count;
    }

    @Override
    public int saveUser(User user) throws Exception {
        int result = 0;
        String sql = "INSERT INTO user (userId, password, userName, userSex, userImg, delTag) VALUES (?, ?, ?, ?, ?, 1)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getUserName());
            pstmt.setInt(4, user.getUserSex());
            pstmt.setString(5, user.getUserImg());

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }
}