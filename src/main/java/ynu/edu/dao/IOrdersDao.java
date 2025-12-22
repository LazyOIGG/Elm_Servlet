package ynu.edu.dao;

import ynu.edu.entity.Orders;
import java.util.List;

public interface IOrdersDao {
    // 保存订单（返回自增ID）
    int saveOrders(Orders orders) throws Exception;

    // 根据订单ID查询订单详情
    Orders getOrdersById(Integer orderId) throws Exception;

    // 根据用户ID查询订单列表
    List<Orders> listOrdersByUserId(String userId) throws Exception;
}