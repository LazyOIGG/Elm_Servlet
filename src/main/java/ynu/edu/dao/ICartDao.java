package ynu.edu.dao;

import ynu.edu.entity.Cart;
import java.util.List;

public interface ICartDao {
    // 查询购物车（可根据条件查询）
    List<Cart> listCart(Cart cart) throws Exception;

    // 保存购物车项
    int saveCart(Cart cart) throws Exception;

    // 更新购物车项数量
    int updateCart(Cart cart) throws Exception;

    // 移除购物车项
    int removeCart(Cart cart) throws Exception;
}