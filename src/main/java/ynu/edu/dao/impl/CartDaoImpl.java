package ynu.edu.dao.impl;

import ynu.edu.dao.ICartDao;
import ynu.edu.entity.Cart;
import ynu.edu.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartDaoImpl implements ICartDao {

    @Override
    public List<Cart> listCart(Cart cart) throws Exception {
        List<Cart> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM cart WHERE userId = ?");

        if (cart.getBusinessId() != null) {
            sql.append(" AND businessId = ").append(cart.getBusinessId());
        }
        if (cart.getFoodId() != null) {
            sql.append(" AND foodId = ").append(cart.getFoodId());
        }
        sql.append(" ORDER BY cartId");

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            pstmt.setString(1, cart.getUserId());
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Cart c = new Cart();
                c.setCartId(rs.getInt("cartId"));
                c.setFoodId(rs.getInt("foodId"));
                c.setBusinessId(rs.getInt("businessId"));
                c.setUserId(rs.getString("userId"));
                c.setQuantity(rs.getInt("quantity"));
                list.add(c);
            }
        } finally {
            DBUtil.close(pstmt, rs);
        }

        return list;
    }

    @Override
    public int saveCart(Cart cart) throws Exception {
        int result = 0;
        String sql = "INSERT INTO cart (foodId, businessId, userId, quantity) VALUES (?, ?, ?, 1)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, cart.getFoodId());
            pstmt.setInt(2, cart.getBusinessId());
            pstmt.setString(3, cart.getUserId());

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }

    @Override
    public int updateCart(Cart cart) throws Exception {
        int result = 0;
        String sql = "UPDATE cart SET quantity = ? WHERE userId = ? AND businessId = ? AND foodId = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, cart.getQuantity());
            pstmt.setString(2, cart.getUserId());
            pstmt.setInt(3, cart.getBusinessId());
            pstmt.setInt(4, cart.getFoodId());

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }

    @Override
    public int removeCart(Cart cart) throws Exception {
        int result = 0;
        StringBuilder sql = new StringBuilder("DELETE FROM cart WHERE userId = ? AND businessId = ?");

        if (cart.getFoodId() != null) {
            sql.append(" AND foodId = ").append(cart.getFoodId());
        }

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            pstmt.setString(1, cart.getUserId());
            pstmt.setInt(2, cart.getBusinessId());

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }
}