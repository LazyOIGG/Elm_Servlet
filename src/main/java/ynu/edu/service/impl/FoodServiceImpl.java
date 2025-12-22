package ynu.edu.service.impl;

import ynu.edu.dao.IFoodDao;
import ynu.edu.dao.impl.FoodDaoImpl;
import ynu.edu.entity.Food;
import ynu.edu.service.IFoodService;
import ynu.edu.util.DBUtil;

import java.util.ArrayList;
import java.util.List;

public class FoodServiceImpl implements IFoodService {

    private IFoodDao foodDao = new FoodDaoImpl();

    @Override
    public List<Food> listFoodByBusinessId(Integer businessId) {
        List<Food> list = new ArrayList<>();
        try {
            DBUtil.getConnection();
            list = foodDao.listFoodByBusinessId(businessId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return list;
    }
}