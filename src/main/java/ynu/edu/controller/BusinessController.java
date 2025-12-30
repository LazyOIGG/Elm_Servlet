package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ynu.edu.entity.Business;
import ynu.edu.service.IBusinessService;
import ynu.edu.service.impl.BusinessServiceImpl;

import java.util.List;
import java.util.Map;

/**
 * 路由示例：
 *  - /business/listBusinessByOrderTypeId
 *  - /business/getBusinessById
 */
public class BusinessController {

    private final IBusinessService businessService = new BusinessServiceImpl();

    /** 根据点餐分类查询商家 */
    public List<Business> listBusinessByOrderTypeId(HttpServletRequest req, HttpServletResponse resp) {
        Integer orderTypeId = ControllerUtil.intParam(req, "orderTypeId");
        if (orderTypeId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("orderTypeId");
            if (v != null) orderTypeId = Integer.valueOf(v.toString());
        }
        return businessService.listBusinessByOrderTypeId(orderTypeId);
    }

    /** 根据商家ID查询商家信息 */
    public Business getBusinessById(HttpServletRequest req, HttpServletResponse resp) {
        Integer businessId = ControllerUtil.intParam(req, "businessId");
        if (businessId == null) {
            Business b = ControllerUtil.readJson(req, Business.class);
            if (b != null) businessId = b.getBusinessId();
            if (businessId == null) {
                Map<String, Object> m = ControllerUtil.readJsonMap(req);
                Object v = m.get("businessId");
                if (v != null) businessId = Integer.valueOf(v.toString());
            }
        }
        return businessService.getBusinessById(businessId);
    }
}
