package ynu.edu.service.impl;

import ynu.edu.dao.*;
import ynu.edu.dao.impl.*;
import ynu.edu.entity.Cart;
import ynu.edu.entity.OrderDetailet;
import ynu.edu.entity.Orders;
import ynu.edu.service.IOrdersService;
import ynu.edu.util.CommonUtil;
import ynu.edu.util.DBUtil;

import java.util.ArrayList;
import java.util.List;

public class OrdersServiceImpl implements IOrdersService {

    private ICartDao cartDao = new CartDaoImpl();
    private IOrdersDao ordersDao = new OrdersDaoImpl();
    private IOrderDetailetDao orderDetailetDao = new OrderDetailetDaoImpl();

    @Override
    public int createOrders(String userId, Integer businessId, Integer daId, Double orderTotal) {
        int orderId = 0;

        try {
            // 开启事务
            DBUtil.beginTransaction();

            // 1. 查询当前用户购物车中当前商家的所有食品
            Cart cart = new Cart();
            cart.setUserId(userId);
            cart.setBusinessId(businessId);
            List<Cart> cartList = cartDao.listCart(cart);

            if (cartList.isEmpty()) {
                throw new RuntimeException("购物车为空");
            }

            // 2. 创建订单
            Orders orders = new Orders();
            orders.setUserId(userId);
            orders.setBusinessId(businessId);
            orders.setDaId(daId);
            orders.setOrderTotal(orderTotal);
            orders.setOrderDate(CommonUtil.getCurrentDate());
            orders.setOrderState(0);

            orderId = ordersDao.saveOrders(orders);

            // 3. 批量添加订单明细
            List<OrderDetailet> orderDetailetList = new ArrayList<>();
            for (Cart c : cartList) {
                OrderDetailet od = new OrderDetailet();
                od.setOrderId(orderId);
                od.setFoodId(c.getFoodId());
                od.setQuantity(c.getQuantity());
                orderDetailetList.add(od);
            }
            orderDetailetDao.saveOrderDetailetBatch(orderDetailetList);

            // 4. 清空购物车
            cartDao.removeCart(cart);

            // 提交事务
            DBUtil.commitTransaction();

        } catch (Exception e) {
            orderId = 0;
            try {
                DBUtil.rollbackTransaction();
            } catch (Exception e1) {
                e1.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }

        return orderId;
    }

    @Override
    public Orders getOrdersById(Integer orderId) {
        Orders orders = null;
        try {
            DBUtil.getConnection();
            orders = ordersDao.getOrdersById(orderId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return orders;
    }

    @Override
    public List<Orders> listOrdersByUserId(String userId) {
        List<Orders> list = new ArrayList<>();
        try {
            DBUtil.getConnection();
            list = ordersDao.listOrdersByUserId(userId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return list;
    }
}