package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ynu.edu.entity.DeliveryAddress;
import ynu.edu.service.IDeliveryAddressService;
import ynu.edu.service.impl.DeliveryAddressServiceImpl;

import java.util.List;
import java.util.Map;

/**
 * 路由示例：
 *  - /deliveryAddress/listDeliveryAddressByUserId
 *  - /deliveryAddress/getDeliveryAddressById
 *  - /deliveryAddress/saveDeliveryAddress
 *  - /deliveryAddress/updateDeliveryAddress
 *  - /deliveryAddress/removeDeliveryAddress
 */
public class DeliveryAddressController {

    private final IDeliveryAddressService addressService = new DeliveryAddressServiceImpl();

    public List<DeliveryAddress> listDeliveryAddressByUserId(HttpServletRequest req, HttpServletResponse resp) {
        String userId = ControllerUtil.param(req, "userId");
        if (userId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("userId");
            if (v != null) userId = v.toString();
        }
        return addressService.listDeliveryAddressByUserId(userId);
    }

    public DeliveryAddress getDeliveryAddressById(HttpServletRequest req, HttpServletResponse resp) {
        Integer daId = ControllerUtil.intParam(req, "daId");
        if (daId == null) {
            DeliveryAddress a = ControllerUtil.readJson(req, DeliveryAddress.class);
            if (a != null) daId = a.getDaId();
            if (daId == null) {
                Map<String, Object> m = ControllerUtil.readJsonMap(req);
                Object v = m.get("daId");
                if (v != null) daId = Integer.valueOf(v.toString());
            }
        }
        return addressService.getDeliveryAddressById(daId);
    }

    public Integer saveDeliveryAddress(HttpServletRequest req, HttpServletResponse resp) {
        DeliveryAddress a = ControllerUtil.readJson(req, DeliveryAddress.class);
        if (a == null) a = buildFromParams(req);
        return addressService.saveDeliveryAddress(a);
    }

    public Integer updateDeliveryAddress(HttpServletRequest req, HttpServletResponse resp) {
        DeliveryAddress a = ControllerUtil.readJson(req, DeliveryAddress.class);
        if (a == null) a = buildFromParams(req);
        return addressService.updateDeliveryAddress(a);
    }

    public Integer removeDeliveryAddress(HttpServletRequest req, HttpServletResponse resp) {
        Integer daId = ControllerUtil.intParam(req, "daId");
        if (daId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("daId");
            if (v != null) daId = Integer.valueOf(v.toString());
        }
        return addressService.removeDeliveryAddress(daId);
    }

    private DeliveryAddress buildFromParams(HttpServletRequest req) {
        DeliveryAddress a = new DeliveryAddress();
        a.setDaId(ControllerUtil.intParam(req, "daId"));
        a.setUserId(ControllerUtil.param(req, "userId"));
        a.setContactName(ControllerUtil.param(req, "contactName"));
        a.setContactTel(ControllerUtil.param(req, "contactTel"));
        a.setAddress(ControllerUtil.param(req, "address"));

        Integer sex = ControllerUtil.intParam(req, "contactSex");
        if (sex == null) sex = ControllerUtil.intParam(req, "sex"); // 兼容旧前端字段
        a.setContactSex(sex);

        return a;
    }
}
