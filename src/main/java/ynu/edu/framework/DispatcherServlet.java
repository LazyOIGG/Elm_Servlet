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

@WebServlet(name = "DispatcherServlet", urlPatterns = "/*")
public class DispatcherServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String path = req.getServletPath();
        System.out.println("Request path: " + path);

        // 检查是否是根路径
        if (path.equals("/") || !path.contains("/")) {
            resp.sendError(404, "Invalid request path");
            return;
        }

        // 提取路径部分
        String[] parts = path.substring(1).split("/");
        if (parts.length < 2) {
            resp.sendError(404, "Invalid path format");
            return;
        }

        String className = parts[0].substring(0, 1).toUpperCase() + parts[0].substring(1) + "Controller";
        String methodName = parts[1];

        System.out.println("Loading class: " + className + ", method: " + methodName);

        try {
            Class<?> clazz = Class.forName("ynu.edu.controller." + className);
            Object controller = clazz.getDeclaredConstructor().newInstance();
            Method method = clazz.getMethod(methodName, HttpServletRequest.class, HttpServletResponse.class);
            Object result = method.invoke(controller, req, resp);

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

    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 处理CORS预检请求
        resp.setHeader("Access-Control-Allow-Origin", "http://localhost:8086");
        resp.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE, PUT");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}