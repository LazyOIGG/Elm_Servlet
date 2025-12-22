package ynu.edu.dao;

import ynu.edu.entity.Business;
import java.util.List;

public interface IBusinessDao {
    // 1. 根据点餐分类查询商家
    List<Business> listBusinessByOrderTypeId(Integer orderTypeId) throws Exception;

    // 2. 根据商家ID查询商家信息
    Business getBusinessById(Integer businessId) throws Exception;
}