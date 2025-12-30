package ynu.edu.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;

import java.io.BufferedReader;
import java.util.Collections;
import java.util.Map;

/**
 * 简单工具：在自定义 DispatcherServlet(反射调用) 模式下，用于读取请求参数/JSON。
 */
public class ControllerUtil {

    private static final ObjectMapper OM = new ObjectMapper();

    public static <T> T readJson(HttpServletRequest req, Class<T> clazz) {
        try {
            String body = readBody(req);
            if (body == null || body.isBlank()) return null;
            return OM.readValue(body, clazz);
        } catch (Exception e) {
            return null;
        }
    }

    public static Map<String, Object> readJsonMap(HttpServletRequest req) {
        try {
            String body = readBody(req);
            if (body == null || body.isBlank()) return Collections.emptyMap();
            return OM.readValue(body, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            return Collections.emptyMap();
        }
    }

    public static String param(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        if (v != null && !v.isBlank()) return v;
        return null;
    }

    public static Integer intParam(HttpServletRequest req, String name) {
        String v = param(req, name);
        if (v == null) return null;
        try { return Integer.parseInt(v); } catch (Exception e) { return null; }
    }

    public static Double doubleParam(HttpServletRequest req, String name) {
        String v = param(req, name);
        if (v == null) return null;
        try { return Double.parseDouble(v); } catch (Exception e) { return null; }
    }

    private static String readBody(HttpServletRequest req) {
        try (BufferedReader br = req.getReader()) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
