package ynu.edu.service.impl;

import ynu.edu.dao.IDeliveryAddressDao;
import ynu.edu.dao.impl.DeliveryAddressDaoImpl;
import ynu.edu.entity.DeliveryAddress;
import ynu.edu.service.IDeliveryAddressService;
import ynu.edu.util.DBUtil;

import java.util.ArrayList;
import java.util.List;

public class DeliveryAddressServiceImpl implements IDeliveryAddressService {

    private IDeliveryAddressDao addressDao = new DeliveryAddressDaoImpl();

    @Override
    public List<DeliveryAddress> listDeliveryAddressByUserId(String userId) {
        List<DeliveryAddress> list = new ArrayList<>();
        try {
            DBUtil.getConnection();
            list = addressDao.listDeliveryAddressByUserId(userId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return list;
    }

    @Override
    public DeliveryAddress getDeliveryAddressById(Integer daId) {
        DeliveryAddress address = null;
        try {
            DBUtil.getConnection();
            address = addressDao.getDeliveryAddressById(daId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return address;
    }

    @Override
    public int saveDeliveryAddress(DeliveryAddress deliveryAddress) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = addressDao.saveDeliveryAddress(deliveryAddress);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }

    @Override
    public int updateDeliveryAddress(DeliveryAddress deliveryAddress) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = addressDao.updateDeliveryAddress(deliveryAddress);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }

    @Override
    public int removeDeliveryAddress(Integer daId) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = addressDao.removeDeliveryAddress(daId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }
}