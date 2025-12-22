package ynu.edu.service.impl;

import ynu.edu.dao.IUserDao;
import ynu.edu.dao.impl.UserDaoImpl;
import ynu.edu.entity.User;
import ynu.edu.service.IUserService;
import ynu.edu.util.DBUtil;

public class UserServiceImpl implements IUserService {

    private IUserDao userDao = new UserDaoImpl();

    @Override
    public User getUserByIdByPass(String userId, String password) {
        User user = null;
        try {
            DBUtil.getConnection();
            user = userDao.getUserByIdByPass(userId, password);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return user;
    }

    @Override
    public int getUserById(String userId) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = userDao.getUserById(userId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }

    @Override
    public int saveUser(User user) {
        int result = 0;
        try {
            DBUtil.getConnection();
            result = userDao.saveUser(user);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close();
        }
        return result;
    }
}