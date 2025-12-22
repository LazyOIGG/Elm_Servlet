package ynu.edu.service;

import ynu.edu.entity.User;

public interface IUserService {
    User getUserByIdByPass(String userId, String password);

    int getUserById(String userId);

    int saveUser(User user);
}