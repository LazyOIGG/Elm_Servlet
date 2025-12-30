package ynu.edu.framework;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;

@WebServlet("/")
public class DispatcherServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String path = req.getServletPath();
        System.out.println("Request path: " + path); // 添加日志

        // 确保路径格式正确
        if (path.equals("/") || !path.contains("/")) {
            resp.sendError(404, "Invalid request path");
            return;
        }

        // 提取类名和方法名
        String className = "";
        String methodName = "";

        try {
            // 移除开头的"/"，然后分割
            String[] parts = path.substring(1).split("/");
            if (parts.length >= 2) {
                // 类名：首字母大写 + Controller，例如 user -> UserController
                className = parts[0].substring(0, 1).toUpperCase() + parts[0].substring(1) + "Controller";
                methodName = parts[1];
            } else {
                resp.sendError(404, "Invalid path format");
                return;
            }

            System.out.println("Loading class: " + className + ", method: " + methodName);

            // 使用正确的包路径
            Class<?> clazz = Class.forName("ynu.edu.controller." + className);
            Object controller = clazz.getDeclaredConstructor().newInstance();
            Method method = clazz.getMethod(methodName, HttpServletRequest.class, HttpServletResponse.class);
            Object result = method.invoke(controller, req, resp);

            // 如果方法返回结果，则序列化为JSON
            if (result != null) {
                ObjectMapper om = new ObjectMapper();
                PrintWriter out = resp.getWriter();
                out.print(om.writeValueAsString(result));
                out.flush();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            resp.sendError(404, "Controller not found: " + className);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            resp.sendError(404, "Method not found: " + methodName);
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Server Error: " + e.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}