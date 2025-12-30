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

/**
 * 自定义前端控制器：将 /{controller}/{method} 映射到 ynu.edu.controller 下的控制器方法
 *
 * 支持两种 URL 写法：
 *   1) /user/getUserByIdByPass            -> UserController.getUserByIdByPass(...)
 *   2) /UserController/getUserByIdByPass  -> UserController.getUserByIdByPass(...)   （兼容前端写死 Controller 的情况）
 */
@WebServlet(name = "DispatcherServlet", urlPatterns = "/*")
public class DispatcherServlet extends HttpServlet {

    private static final ObjectMapper OM = new ObjectMapper();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        String contextPath = req.getContextPath();     // /elm_api
        String requestUri = req.getRequestURI();       // /elm_api/user/getUserByIdByPass
        String path = requestUri.substring(contextPath.length()); // /user/getUserByIdByPass

        path = normalizePath(path);

        System.out.println("RequestURI=" + requestUri + ", ContextPath=" + contextPath + ", Path=" + path);

        if (path == null || path.isBlank() || "/".equals(path)) {
            resp.setContentType("text/plain;charset=UTF-8");
            resp.getWriter().print("Elm API is running. Try /hello/hello or /user/getUserByIdByPass");
            return;
        }

        if (!path.startsWith("/")) {
            resp.sendError(404, "Invalid request path");
            return;
        }

        String[] parts = path.substring(1).split("/");
        if (parts.length < 2 || parts[0].isBlank() || parts[1].isBlank()) {
            resp.sendError(404, "Invalid path format. Use /{controller}/{method}");
            return;
        }

        String controllerSegmentRaw = parts[0];
        String methodName = parts[1];

        String baseName = normalizeControllerBaseName(controllerSegmentRaw);

        String className = baseName + "Controller";
        String fqcn = "ynu.edu.controller." + className;

        System.out.println("Dispatch to: " + fqcn + "#" + methodName);

        try {
            Class<?> clazz = Class.forName(fqcn);
            Object controller = clazz.getDeclaredConstructor().newInstance();

            Method method = clazz.getMethod(methodName, HttpServletRequest.class, HttpServletResponse.class);

            Object result = method.invoke(controller, req, resp);

            // 如果 controller 已经自己写了 resp.getWriter()，resp 会 committed，这里就不要再输出 JSON
            if (result != null && !resp.isCommitted()) {
                PrintWriter out = resp.getWriter();
                out.print(OM.writeValueAsString(result));
                out.flush();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            resp.sendError(404, "Controller not found: " + className);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            resp.sendError(404, "Method not found: " + methodName);
        } catch (Exception e) {
            // 反射调用时，真正的业务异常通常在 e.getCause()
            Throwable cause = e.getCause();
            if (cause != null) {
                cause.printStackTrace();
            } else {
                e.printStackTrace();
            }
            resp.sendError(500, "Server Error");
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
        resp.setHeader("Access-Control-Allow-Origin", "http://localhost:8086");
        resp.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE, PUT");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        resp.setStatus(HttpServletResponse.SC_OK);
    }

    private String normalizePath(String path) {
        if (path == null) return null;

        int q = path.indexOf('?');
        if (q >= 0) path = path.substring(0, q);

        while (path.contains("//")) {
            path = path.replace("//", "/");
        }
        return path;
    }

    private String normalizeControllerBaseName(String raw) {
        if (raw == null) return "";

        raw = raw.trim();
        if (raw.isEmpty()) return "";

        // 反复去掉 Controller 后缀（忽略大小写）
        while (raw.toLowerCase().endsWith("controller")) {
            raw = raw.substring(0, raw.length() - "controller".length());
        }

        // 首字母大写，其余保持原样（支持 deliveryAddress -> DeliveryAddress）
        if (raw.length() == 1) return raw.toUpperCase();
        return Character.toUpperCase(raw.charAt(0)) + raw.substring(1);
    }
}