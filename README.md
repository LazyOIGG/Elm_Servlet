# Elm 外卖系统 - Servlet + JDBC + MVC 后端项目（Servlet版）

## 项目概述

本项目是一个基于 **Java Servlet + JDBC + 自定义MVC框架** 开发的外卖系统后端服务，实现了用户管理、商家浏览、购物车、订单管理、配送地址管理等核心功能。
项目采用分层架构：**Controller → Service → Dao → Entity**，并通过自定义 `DispatcherServlet` 实现类似 Spring MVC 的前端控制器功能。

---

## 技术栈

### 后端技术

* **Java 17+ / Java 8+（均可运行）**
* **Jakarta Servlet API**（Servlet Web 项目）
* **JDBC + MySQL**
* **Jackson ObjectMapper**（JSON响应）
* **Maven**（依赖与构建管理）
* **Tomcat 10+**（推荐）
* **JUnit**（单元测试）

### 前端技术（配套项目）

* **Vue 3**
* **Vue Router**
* **Element Plus**
* **Axios**

---

## 项目结构说明

```txt
Elm_Servlet
├── src/main/java/ynu/edu/
│   ├── controller/                 # 控制器层（接口入口）
│   │   ├── UserController.java
│   │   ├── BusinessController.java
│   │   ├── FoodController.java
│   │   ├── CartController.java
│   │   ├── OrdersController.java
│   │   └── DeliveryAddressController.java
│   │
│   ├── service/                    # 服务层接口
│   │   ├── IUserService.java
│   │   ├── IBusinessService.java
│   │   └── ...
│   │
│   ├── service/impl/               # 服务层实现
│   │   ├── UserServiceImpl.java
│   │   ├── OrdersServiceImpl.java
│   │   └── ...
│   │
│   ├── dao/                        # Dao接口层
│   │   ├── IUserDao.java
│   │   ├── IOrdersDao.java
│   │   └── ...
│   │
│   ├── dao/impl/                   # Dao实现层
│   │   ├── UserDaoImpl.java
│   │   ├── OrdersDaoImpl.java
│   │   └── ...
│   │
│   ├── entity/                     # 实体类（数据库表映射）
│   │   ├── User.java
│   │   ├── Business.java
│   │   └── ...
│   │
│   ├── util/                       # 工具类
│   │   ├── DBUtil.java             # 数据库连接工具
│   │   └── CommonUtil.java
│   │
│   ├── filter/
│   │   └── CorsFilter.java         # 跨域过滤器
│   │
│   └── framework/
│       └── DispatcherServlet.java  # 自定义前端控制器（核心）
│
├── src/main/webapp/
│   ├── index.jsp
│   └── WEB-INF/web.xml             # Servlet配置入口
│
├── src/test/java/
│   └── ElmServiceTest.java         # 测试类
│
├── pom.xml
└── README.md
```

---

## 系统核心功能模块

### 1. 用户管理模块

* 用户注册
* 用户登录
* 用户信息查询
* 校验用户是否存在

### 2. 商家模块

* 首页商家列表
* 分类查询商家
* 商家详情查询

### 3. 菜品模块

* 根据商家查询菜品列表
* 菜品信息展示

### 4. 购物车模块

* 添加购物车
* 查询购物车
* 更新数量
* 删除购物车商品

### 5. 订单模块

* 创建订单
* 支付订单
* 查询订单列表
* 查询订单详情

### 6. 地址模块

* 查询地址列表
* 新增地址
* 修改地址
* 删除地址

---

## 路由机制说明（DispatcherServlet）

项目使用自定义 `DispatcherServlet` 作为前端控制器，并将所有请求统一映射到：

```txt
/{controller}/{method}
```

示例：

* `/user/getUserByIdByPass` → `UserController.getUserByIdByPass(req, resp)`
* `/UserController/getUserByIdByPass` 也可以访问（兼容前端写死Controller的情况）

> DispatcherServlet 会自动进行 Controller 名称规范化处理并反射调用对应的方法。

---

## 主要API接口

### 用户相关

| 接口路径                      | 功能       | 方法   |
|---------------------------|----------|------|
| `/user/getUserByIdByPass` | 用户登录     | POST |
| `/user/getUserById`       | 查询用户是否存在 | POST |
| `/user/saveUser`          | 用户注册     | POST |

### 商家相关

| 接口路径                                  | 功能     | 方法   |
|---------------------------------------|--------|------|
| `/business/listBusinessByOrderTypeId` | 分类查询商家 | POST |
| `/business/getBusinessById`           | 商家详情   | POST |

### 菜品相关

| 接口路径                         | 功能     | 方法   |
|------------------------------|--------|------|
| `/food/listFoodByBusinessId` | 查询商家菜品 | POST |

### 购物车相关

| 接口路径               | 功能      | 方法   |
|--------------------|---------|------|
| `/cart/listCart`   | 查询购物车   | POST |
| `/cart/saveCart`   | 加入购物车   | POST |
| `/cart/updateCart` | 更新数量    | POST |
| `/cart/removeCart` | 删除购物车商品 | POST |

### 订单相关

| 接口路径                         | 功能     | 方法   |
|------------------------------|--------|------|
| `/orders/createOrders`       | 创建订单   | POST |
| `/orders/listOrdersByUserId` | 查询订单列表 | POST |
| `/orders/getOrdersById`      | 查询订单详情 | POST |
| `/orders/payOrders`          | 支付订单   | POST |

### 地址相关

| 接口路径                                           | 功能     | 方法   |
|------------------------------------------------|--------|------|
| `/deliveryAddress/listDeliveryAddressByUserId` | 查询地址列表 | POST |
| `/deliveryAddress/saveDeliveryAddress`         | 新增地址   | POST |
| `/deliveryAddress/updateDeliveryAddress`       | 修改地址   | POST |
| `/deliveryAddress/removeDeliveryAddress`       | 删除地址   | POST |

---

## 环境配置

### 1. 数据库准备

建议使用 MySQL 8.0+，创建数据库：

```sql
CREATE DATABASE elm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

然后执行项目提供的 SQL 脚本（你已上传的 `.sql` 文件）生成表结构与数据。

---

### 2. 修改数据库连接配置（DBUtil.java）

打开：

```txt
src/main/java/ynu/edu/util/DBUtil.java
```

修改连接参数：

```java
private static final String URL = "jdbc:mysql://localhost:3306/elm?useSSL=false&serverTimezone=Asia/Shanghai";
private static final String USER = "root";
private static final String PASSWORD = "你的数据库密码";
```

---

## 运行方式（Tomcat部署）

### 方式一：IDEA部署（推荐）

1. 打开项目 `Elm_Servlet`
2. 配置 Tomcat Server
3. Deploy 项目为 **war exploded**
4. 启动 Tomcat

启动后访问：

```txt
http://localhost:8084/elm_api/
```

其中 `/elm_api` 为项目 ContextPath（可在 Tomcat 配置或 web.xml 中调整）

---

### 方式二：打包 war 并部署到 Tomcat

```bash
mvn clean package
```

生成：

```txt
target/Elm_Servlet.war
```

复制到 Tomcat 的 `webapps/` 目录下，然后启动 Tomcat。

---

## 跨域说明

项目使用 `CorsFilter.java` 进行跨域处理，使得 Vue 前端（例如 `http://localhost:8086`）可以正常访问后端接口。

---

## 测试方式

### 1. JUnit测试

运行：

```txt
src/test/java/ElmServiceTest.java
```

用于测试 Service 层业务逻辑。

### 2. Postman测试

推荐使用 Postman 发送 JSON 请求进行测试。

示例：

POST `http://localhost:8080/elm_api/user/getUserByIdByPass`

Body（JSON）：

```json
{
  "userId": "12345678901",
  "password": "123456"
}
```

---

## 常见问题

### 1. 404 找不到接口

请确认访问路径符合：

```txt
/{controller}/{method}
```

比如：

✅ `/user/getUserByIdByPass`

❌ `/api/user/login`

---

### 2. 跨域错误

确保已经启用了 `CorsFilter`，或者浏览器控制台确认请求头中 `Access-Control-Allow-Origin` 正常返回。

---

### 3. 数据库连接失败

* MySQL 服务是否启动
* URL、用户名、密码是否正确
* 数据库是否已经创建并导入表结构

---

## 项目特点

1. **自定义MVC框架**：通过 `DispatcherServlet` 实现类似 Spring MVC 的控制器映射方式
2. **分层架构清晰**：Controller-Service-Dao-Entity 解耦
3. **JSON统一输出**：所有接口返回 JSON，便于前后端分离
4. **支持Vue前端访问**：跨域配置完善
5. **可扩展性强**：未来可平滑迁移至 SpringBoot 版本

---

## 许可证

本项目用于课程实践与学习，非商业用途。
