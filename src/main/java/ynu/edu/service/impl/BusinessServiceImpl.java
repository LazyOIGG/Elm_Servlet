package ynu.edu.service.impl;

import ynu.edu.dao.IBusinessDao;
import ynu.edu.dao.impl.BusinessDaoImpl;
import ynu.edu.entity.Business;
import ynu.edu.service.IBusinessService;
import ynu.edu.util.DBUtil;

import java.util.ArrayList;
import java.util.List;

public class BusinessServiceImpl implements IBusinessService {

    private IBusinessDao businessDao = new BusinessDaoImpl();

    @Override
    public List<Business> listBusinessByOrderTypeId(Integer orderTypeId) {
        List<Business> list = new ArrayList<>();
        try {
            DBUtil.getConnection();
            list = businessDao.listBusinessByOrderTypeId(orderTypeId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return list;
    }

    @Override
    public Business getBusinessById(Integer businessId) {
        Business business = null;
        try {
            DBUtil.getConnection();
            business = businessDao.getBusinessById(businessId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return business;
    }
}