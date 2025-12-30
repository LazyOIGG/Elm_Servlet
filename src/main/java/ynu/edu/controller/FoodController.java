package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ynu.edu.entity.Food;
import ynu.edu.service.IFoodService;
import ynu.edu.service.impl.FoodServiceImpl;

import java.util.List;
import java.util.Map;

/**
 * 路由示例：
 *  - /food/listFoodByBusinessId
 */
public class FoodController {

    private final IFoodService foodService = new FoodServiceImpl();

    /** 根据商家ID查询食品列表 */
    public List<Food> listFoodByBusinessId(HttpServletRequest req, HttpServletResponse resp) {
        Integer businessId = ControllerUtil.intParam(req, "businessId");
        if (businessId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("businessId");
            if (v != null) businessId = Integer.valueOf(v.toString());
        }
        return foodService.listFoodByBusinessId(businessId);
    }
}
