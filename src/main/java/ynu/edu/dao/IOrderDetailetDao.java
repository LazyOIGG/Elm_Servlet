package ynu.edu.dao;

import ynu.edu.entity.OrderDetailet;
import java.util.List;

public interface IOrderDetailetDao {
    // 根据订单ID查询订单明细
    List<OrderDetailet> listOrderDetailetByOrderId(Integer orderId) throws Exception;

    // 批量保存订单明细
    int saveOrderDetailetBatch(List<OrderDetailet> list) throws Exception;
}