import org.junit.Test;
import ynu.edu.entity.Business;
import ynu.edu.entity.Food;
import ynu.edu.entity.User;
import ynu.edu.service.impl.BusinessServiceImpl;
import ynu.edu.service.impl.FoodServiceImpl;
import ynu.edu.service.impl.OrdersServiceImpl;
import ynu.edu.service.impl.UserServiceImpl;
import ynu.edu.entity.Cart;
import ynu.edu.service.impl.CartServiceImpl;

import java.util.List;

import static org.junit.Assert.*;

/**
 Servlet版项目 JUnit 单元测试

 覆盖核心业务：用户登录、商家查询、食品查询、创建订单
**/
public class ElmServiceTest {

    /**

     * 测试用例1：用户登录测试
     * 目标：验证 userId + password 能正确查询到用户对象
     */
    @Test
    public void testUserLogin() {
        UserServiceImpl userService = new UserServiceImpl();

        String userId = "11111111111";
        String password = "123456";

        User user = userService.getUserByIdByPass(userId, password);

        assertNotNull("登录失败：返回用户对象为空，请检查 user 表是否存在该用户或SQL是否正确", user);
        assertEquals("userId 不匹配", userId, user.getUserId());

        System.out.println("【testUserLogin】登录测试通过，用户姓名：" + user.getUserName());
    }

    /**
     * 测试用例2：按分类查询商家列表测试
     * 目标：根据 orderTypeId 查询商家列表，验证列表非空
     */
    @Test
    public void testListBusinessByOrderTypeId() {
        BusinessServiceImpl businessService = new BusinessServiceImpl();

        int orderTypeId = 1;

        List<Business> list = businessService.listBusinessByOrderTypeId(orderTypeId);

        assertNotNull("商家列表返回为 null，请检查数据库连接或业务SQL", list);
        assertTrue("商家列表为空，请检查 business 表中是否存在 orderTypeId=1 的商家数据", list.size() > 0);

        System.out.println("【testListBusinessByOrderTypeId】商家查询测试通过，商家数量：" + list.size());
        System.out.println("【testListBusinessByOrderTypeId】第一个商家名称：" + list.get(0).getBusinessName());
    }

    /**
     * 测试用例3：按商家查询食品列表测试
     * 目标：根据 businessId 查询食品列表，验证列表非空
     */
    @Test
    public void testListFoodByBusinessId() {
        FoodServiceImpl foodService = new FoodServiceImpl();

        int businessId = 10001;

        List<Food> list = foodService.listFoodByBusinessId(businessId);

        assertNotNull("食品列表返回为 null，请检查数据库连接或业务SQL", list);
        assertTrue("食品列表为空，请检查 food 表中是否存在 businessId=10001 的食品数据", list.size() > 0);

        System.out.println("【testListFoodByBusinessId】食品查询测试通过，食品数量：" + list.size());
        System.out.println("【testListFoodByBusinessId】第一个食品名称：" + list.get(0).getFoodName());
    }

    /**
     * 测试用例4：创建订单测试
     * 目标：调用 createOrders(userId,businessId,daId,orderTotal) 创建订单，返回 orderId > 0
     *
     * 注意：
     * 这里必须传入 4 个参数，因为 IOrdersService.createOrders 的方法签名就是 4 个参数形式
     */
    @Test
    public void testCreateOrders() {
        CartServiceImpl cartService = new CartServiceImpl();
        OrdersServiceImpl ordersService = new OrdersServiceImpl();

        String userId = "11111111111";
        Integer businessId = 10001;
        Integer daId = 1;
        Double orderTotal = 36.6;

        // 1）先往购物车插入一条数据（保证购物车不为空）
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setBusinessId(businessId);
        cart.setFoodId(1);      // foodId 必须是该商家的食品（确保 food 表中存在）
        cart.setQuantity(1);    // 数量大于0

        int saveResult = cartService.saveCart(cart);
        assertTrue("购物车添加失败，请检查 foodId 是否存在或SQL是否正确", saveResult > 0);

        System.out.println("【testCreateOrders】购物车添加成功！");

        // 2）再创建订单
        int orderId = ordersService.createOrders(userId, businessId, daId, orderTotal);

        assertTrue("创建订单失败：orderId <= 0", orderId > 0);

        System.out.println("【testCreateOrders】创建订单成功，订单号：" + orderId);
    }


}