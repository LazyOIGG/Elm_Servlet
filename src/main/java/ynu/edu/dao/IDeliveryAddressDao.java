package ynu.edu.dao;

import ynu.edu.entity.DeliveryAddress;
import java.util.List;

public interface IDeliveryAddressDao {
    // 根据用户ID查询配送地址
    List<DeliveryAddress> listDeliveryAddressByUserId(String userId) throws Exception;

    // 根据地址ID查询配送地址
    DeliveryAddress getDeliveryAddressById(Integer daId) throws Exception;

    // 保存配送地址
    int saveDeliveryAddress(DeliveryAddress deliveryAddress) throws Exception;

    // 更新配送地址
    int updateDeliveryAddress(DeliveryAddress deliveryAddress) throws Exception;

    // 删除配送地址
    int removeDeliveryAddress(Integer daId) throws Exception;
}