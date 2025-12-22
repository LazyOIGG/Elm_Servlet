package ynu.edu.service;

import ynu.edu.entity.Business;

import java.util.List;

public interface IBusinessService {
    List<Business> listBusinessByOrderTypeId(Integer orderTypeId);

    Business getBusinessById(Integer businessId);
}