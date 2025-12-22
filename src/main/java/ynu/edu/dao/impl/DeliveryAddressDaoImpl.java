package ynu.edu.dao.impl;

import ynu.edu.dao.IDeliveryAddressDao;
import ynu.edu.entity.DeliveryAddress;
import ynu.edu.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DeliveryAddressDaoImpl implements IDeliveryAddressDao {

    @Override
    public List<DeliveryAddress> listDeliveryAddressByUserId(String userId) throws Exception {
        List<DeliveryAddress> list = new ArrayList<>();
        String sql = "SELECT * FROM deliveryaddress WHERE userId = ? ORDER BY daId";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                DeliveryAddress address = new DeliveryAddress();
                address.setDaId(rs.getInt("daId"));
                address.setContactName(rs.getString("contactName"));
                address.setContactSex(rs.getInt("contactSex"));
                address.setContactTel(rs.getString("contactTel"));
                address.setAddress(rs.getString("address"));
                address.setUserId(rs.getString("userId"));
                list.add(address);
            }
        } finally {
            DBUtil.close(pstmt, rs);
        }

        return list;
    }

    @Override
    public DeliveryAddress getDeliveryAddressById(Integer daId) throws Exception {
        DeliveryAddress address = null;
        String sql = "SELECT * FROM deliveryaddress WHERE daId = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, daId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                address = new DeliveryAddress();
                address.setDaId(rs.getInt("daId"));
                address.setContactName(rs.getString("contactName"));
                address.setContactSex(rs.getInt("contactSex"));
                address.setContactTel(rs.getString("contactTel"));
                address.setAddress(rs.getString("address"));
                address.setUserId(rs.getString("userId"));
            }
        } finally {
            DBUtil.close(pstmt, rs);
        }

        return address;
    }

    @Override
    public int saveDeliveryAddress(DeliveryAddress deliveryAddress) throws Exception {
        int result = 0;
        String sql = "INSERT INTO deliveryaddress (contactName, contactSex, contactTel, address, userId) VALUES (?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, deliveryAddress.getContactName());
            pstmt.setInt(2, deliveryAddress.getContactSex());
            pstmt.setString(3, deliveryAddress.getContactTel());
            pstmt.setString(4, deliveryAddress.getAddress());
            pstmt.setString(5, deliveryAddress.getUserId());

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }

    @Override
    public int updateDeliveryAddress(DeliveryAddress deliveryAddress) throws Exception {
        int result = 0;
        String sql = "UPDATE deliveryaddress SET contactName = ?, contactSex = ?, contactTel = ?, address = ? WHERE daId = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, deliveryAddress.getContactName());
            pstmt.setInt(2, deliveryAddress.getContactSex());
            pstmt.setString(3, deliveryAddress.getContactTel());
            pstmt.setString(4, deliveryAddress.getAddress());
            pstmt.setInt(5, deliveryAddress.getDaId());

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }

    @Override
    public int removeDeliveryAddress(Integer daId) throws Exception {
        int result = 0;
        String sql = "DELETE FROM deliveryaddress WHERE daId = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, daId);

            result = pstmt.executeUpdate();
        } finally {
            DBUtil.close(pstmt, null);
        }

        return result;
    }
}