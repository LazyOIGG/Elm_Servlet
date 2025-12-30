package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ynu.edu.entity.Orders;
import ynu.edu.service.IOrdersService;
import ynu.edu.service.impl.OrdersServiceImpl;

import java.util.List;
import java.util.Map;

/**
 * 路由示例：
 *  - /orders/createOrders
 *  - /orders/getOrdersById
 *  - /orders/listOrdersByUserId
 */
public class OrdersController {

    private final IOrdersService ordersService = new OrdersServiceImpl();

    /** 创建订单：userId, businessId, daId, orderTotal */
    public Integer createOrders(HttpServletRequest req, HttpServletResponse resp) {
        String userId = ControllerUtil.param(req, "userId");
        Integer businessId = ControllerUtil.intParam(req, "businessId");
        Integer daId = ControllerUtil.intParam(req, "daId");
        Double orderTotal = ControllerUtil.doubleParam(req, "orderTotal");

        if (userId == null || businessId == null || daId == null || orderTotal == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            if (userId == null && m.get("userId") != null) userId = m.get("userId").toString();
            if (businessId == null && m.get("businessId") != null) businessId = Integer.valueOf(m.get("businessId").toString());
            if (daId == null && m.get("daId") != null) daId = Integer.valueOf(m.get("daId").toString());
            if (orderTotal == null && m.get("orderTotal") != null) orderTotal = Double.valueOf(m.get("orderTotal").toString());
        }

        return ordersService.createOrders(userId, businessId, daId, orderTotal);
    }

    public Orders getOrdersById(HttpServletRequest req, HttpServletResponse resp) {
        Integer orderId = ControllerUtil.intParam(req, "orderId");
        if (orderId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("orderId");
            if (v != null) orderId = Integer.valueOf(v.toString());
        }
        return ordersService.getOrdersById(orderId);
    }

    public List<Orders> listOrdersByUserId(HttpServletRequest req, HttpServletResponse resp) {
        String userId = ControllerUtil.param(req, "userId");
        if (userId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("userId");
            if (v != null) userId = v.toString();
        }
        return ordersService.listOrdersByUserId(userId);
    }
}
