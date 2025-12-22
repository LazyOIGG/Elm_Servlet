package ynu.edu.dao.impl;

import ynu.edu.dao.IOrderDetailetDao;
import ynu.edu.entity.OrderDetailet;
import ynu.edu.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderDetailetDaoImpl implements IOrderDetailetDao {

    @Override
    public List<OrderDetailet> listOrderDetailetByOrderId(Integer orderId) throws Exception {
        List<OrderDetailet> list = new ArrayList<>();
        String sql = "SELECT * FROM orderdetailet WHERE orderId = ? ORDER BY odId";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, orderId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                OrderDetailet detail = new OrderDetailet();
                detail.setOdId(rs.getInt("odId"));
                detail.setOrderId(rs.getInt("orderId"));
                detail.setFoodId(rs.getInt("foodId"));
                detail.setQuantity(rs.getInt("quantity"));
                list.add(detail);
            }
        } finally {
            DBUtil.close(pstmt, rs);
        }

        return list;
    }

    @Override
    public int saveOrderDetailetBatch(List<OrderDetailet> list) throws Exception {
        if (list == null || list.isEmpty()) {
            return 0;
        }

        int result = 0;
        StringBuilder sql = new StringBuilder("INSERT INTO orderdetailet (orderId, foodId, quantity) VALUES ");

        for (int i = 0; i < list.size(); i++) {
            sql.append("(?, ?, ?)");
            if (i < list.size() - 1) {
                sql.append(", ");
            }
        }

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql.toString());

            int paramIndex = 1;
            for (OrderDetailet detail : list) {
                pstmt.setInt(paramIndex++, detail.getOrderId());
                pstmt.setInt(paramIndex++, detail.getFoodId());
                pstmt.setInt(paramIndex++, detail.getQuantity());
            }

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }
}