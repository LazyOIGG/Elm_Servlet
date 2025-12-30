package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ynu.edu.entity.Cart;
import ynu.edu.service.ICartService;
import ynu.edu.service.impl.CartServiceImpl;

import java.util.List;

/**
 * 路由示例：
 *  - /cart/listCart
 *  - /cart/saveCart
 *  - /cart/updateCart
 *  - /cart/removeCart
 */
public class CartController {

    private final ICartService cartService = new CartServiceImpl();

    public List<Cart> listCart(HttpServletRequest req, HttpServletResponse resp) {
        Cart cart = buildCartFromReq(req);
        return cartService.listCart(cart);
    }

    public Integer saveCart(HttpServletRequest req, HttpServletResponse resp) {
        Cart cart = buildCartFromReq(req);
        return cartService.saveCart(cart);
    }

    public Integer updateCart(HttpServletRequest req, HttpServletResponse resp) {
        Cart cart = buildCartFromReq(req);
        return cartService.updateCart(cart);
    }

    public Integer removeCart(HttpServletRequest req, HttpServletResponse resp) {
        Cart cart = buildCartFromReq(req);
        return cartService.removeCart(cart);
    }

    private Cart buildCartFromReq(HttpServletRequest req) {
        Cart cart = ControllerUtil.readJson(req, Cart.class);
        if (cart != null) return cart;

        cart = new Cart();
        cart.setUserId(ControllerUtil.param(req, "userId"));
        cart.setBusinessId(ControllerUtil.intParam(req, "businessId"));
        cart.setFoodId(ControllerUtil.intParam(req, "foodId"));
        cart.setQuantity(ControllerUtil.intParam(req, "quantity"));
        return cart;
    }
}
