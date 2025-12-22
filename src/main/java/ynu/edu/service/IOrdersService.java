package ynu.edu.service;

import ynu.edu.entity.Orders;

import java.util.List;

public interface IOrdersService {
    int createOrders(String userId, Integer businessId, Integer daId, Double orderTotal);

    Orders getOrdersById(Integer orderId);

    List<Orders> listOrdersByUserId(String userId);
}