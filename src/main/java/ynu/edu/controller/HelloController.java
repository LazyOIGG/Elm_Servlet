package ynu.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * 路由示例：
 *  - /hello/hello
 */
public class HelloController {

    public Map<String, Object> hello(HttpServletRequest req, HttpServletResponse resp) {
        Map<String, Object> m = new HashMap<>();
        m.put("message", "hello");
        m.put("path", req.getServletPath());
        return m;
    }
}
