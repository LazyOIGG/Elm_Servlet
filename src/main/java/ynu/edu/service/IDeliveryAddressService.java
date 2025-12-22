package ynu.edu.service;

import ynu.edu.entity.DeliveryAddress;

import java.util.List;

public interface IDeliveryAddressService {
    List<DeliveryAddress> listDeliveryAddressByUserId(String userId);

    DeliveryAddress getDeliveryAddressById(Integer daId);

    int saveDeliveryAddress(DeliveryAddress deliveryAddress);

    int updateDeliveryAddress(DeliveryAddress deliveryAddress);

    int removeDeliveryAddress(Integer daId);
}