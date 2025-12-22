package ynu.edu.dao;

import ynu.edu.entity.User;

public interface IUserDao {
    // 根据用户ID和密码查询用户
    User getUserByIdByPass(String userId, String password) throws Exception;

    // 根据用户ID查询用户数量（用于判断用户是否存在）
    int getUserById(String userId) throws Exception;

    // 保存用户（注册）
    int saveUser(User user) throws Exception;
}