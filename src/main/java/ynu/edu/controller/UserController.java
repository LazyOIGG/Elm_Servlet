package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ynu.edu.entity.User;
import ynu.edu.service.IUserService;
import ynu.edu.service.impl.UserServiceImpl;

import java.util.Map;

/**
 * 路由示例：
 *  - /user/getUserByIdByPass
 *  - /user/getUserById
 *  - /user/saveUser
 */
public class UserController {

    private final IUserService userService = new UserServiceImpl();

    /** 登录：userId + password -> 返回 User */
    public User getUserByIdByPass(HttpServletRequest req, HttpServletResponse resp) {
        String userId = ControllerUtil.param(req, "userId");
        String password = ControllerUtil.param(req, "password");

        if (userId == null || password == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            if (userId == null && m.get("userId") != null) userId = m.get("userId").toString();
            if (password == null && m.get("password") != null) password = m.get("password").toString();
        }

        return userService.getUserByIdByPass(userId, password);
    }

    /** 判断用户是否存在：返回 int（一般为0/1） */
    public Integer getUserById(HttpServletRequest req, HttpServletResponse resp) {
        String userId = ControllerUtil.param(req, "userId");
        if (userId == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            Object v = m.get("userId");
            if (v != null) userId = v.toString();
        }
        return userService.getUserById(userId);
    }

    /** 注册：接收 User JSON */
    public Integer saveUser(HttpServletRequest req, HttpServletResponse resp) {
        User user = ControllerUtil.readJson(req, User.class);
        if (user == null) {
            Map<String, Object> m = ControllerUtil.readJsonMap(req);
            user = new User();
            if (m.get("userId") != null) user.setUserId(m.get("userId").toString());
            if (m.get("password") != null) user.setPassword(m.get("password").toString());
            if (m.get("userName") != null) user.setUserName(m.get("userName").toString());
            if (m.get("userSex") != null) user.setUserSex(Integer.valueOf(m.get("userSex").toString()));
        }
        return userService.saveUser(user);
    }
}
