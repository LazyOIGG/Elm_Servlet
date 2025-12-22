package ynu.edu.dao;

import ynu.edu.entity.Food;
import java.util.List;

public interface IFoodDao {
    // 根据商家ID查询食品列表
    List<Food> listFoodByBusinessId(Integer businessId) throws Exception;

    // 根据食品ID查询食品信息
    Food getFoodById(Integer foodId) throws Exception;
}