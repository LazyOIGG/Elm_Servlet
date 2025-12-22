package ynu.edu.framework;

import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
        String className = path.substring(1, path.lastIndexOf("/"));
        String methodName = path.substring(path.lastIndexOf("/") + 1);

        try {
            Class<?> clazz = Class.forName("com.neusoft.elm.controller." + className);
            Object controller = clazz.newInstance();
            Method method = clazz.getMethod(methodName, HttpServletRequest.class);
            Object result = method.invoke(controller, req);

            ObjectMapper om = new ObjectMapper();
            PrintWriter out = resp.getWriter();
            out.print(om.writeValueAsString(result));
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(500, "Server Error");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}