package ynu.edu.service.impl;

import ynu.edu.dao.ICartDao;
import ynu.edu.dao.impl.CartDaoImpl;
import ynu.edu.entity.Cart;
import ynu.edu.service.ICartService;
import ynu.edu.util.DBUtil;

import java.util.ArrayList;
import java.util.List;

public class CartServiceImpl implements ICartService {

    private ICartDao cartDao = new CartDaoImpl();

    @Override
    public List<Cart> listCart(Cart cart) {
        List<Cart> list = new ArrayList<>();
        try {
            DBUtil.getConnection();
            list = cartDao.listCart(cart);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return list;
    }

    @Override
    public int saveCart(Cart cart) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = cartDao.saveCart(cart);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }

    @Override
    public int updateCart(Cart cart) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = cartDao.updateCart(cart);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }

    @Override
    public int removeCart(Cart cart) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = cartDao.removeCart(cart);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }
}