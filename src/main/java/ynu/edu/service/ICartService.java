package ynu.edu.service;

import ynu.edu.entity.Cart;

import java.util.List;

public interface ICartService {
    List<Cart> listCart(Cart cart);

    int saveCart(Cart cart);

    int updateCart(Cart cart);

    int removeCart(Cart cart);
}