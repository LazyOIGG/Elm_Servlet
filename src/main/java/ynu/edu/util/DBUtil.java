package ynu.edu.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtil {
    private static final ThreadLocal<Connection> TL = new ThreadLocal<>();
    private static HikariDataSource dataSource;

    // 静态代码块初始化连接池
    static {
        try {
            HikariConfig config = new HikariConfig();

            // 基本配置
            config.setJdbcUrl("jdbc:mysql://localhost:3306/elm?useSSL=false&characterEncoding=utf8&serverTimezone=Asia/Shanghai");
            config.setUsername("root");
            config.setPassword("Ncy18225889352");

            // 连接池配置
            config.setPoolName("ElmConnectionPool");
            config.setMaximumPoolSize(20);           // 最大连接数
            config.setMinimumIdle(5);                // 最小空闲连接
            config.setConnectionTimeout(30000);      // 连接超时时间（毫秒）
            config.setIdleTimeout(600000);           // 空闲连接超时时间（毫秒）
            config.setMaxLifetime(1800000);          // 连接最大生命周期（毫秒）

            // MySQL优化配置
            config.addDataSourceProperty("cachePrepStmts", "true");
            config.addDataSourceProperty("prepStmtCacheSize", "250");
            config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
            config.addDataSourceProperty("useServerPrepStmts", "true");
            config.addDataSourceProperty("useLocalSessionState", "true");
            config.addDataSourceProperty("rewriteBatchedStatements", "true");
            config.addDataSourceProperty("cacheResultSetMetadata", "true");
            config.addDataSourceProperty("cacheServerConfiguration", "true");
            config.addDataSourceProperty("elideSetAutoCommits", "true");
            config.addDataSourceProperty("maintainTimeStats", "false");

            // 创建数据源
            dataSource = new HikariDataSource(config);

            // 测试连接
            try (Connection conn = dataSource.getConnection()) {
                System.out.println("数据库连接池初始化成功！");
            }

        } catch (SQLException e) {
            System.err.println("数据库连接池初始化失败！");
            e.printStackTrace();
            throw new RuntimeException("数据库连接池初始化失败", e);
        }
    }

    /**
     * 获取数据库连接（从连接池获取）
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = TL.get();
        if (conn == null) {
            // 从连接池获取连接
            conn = dataSource.getConnection();
            TL.set(conn);
        }
        return conn;
    }

    /**
     * 开启事务
     */
    public static void beginTransaction() throws SQLException {
        Connection conn = getConnection();
        if (conn != null) {
            conn.setAutoCommit(false);
        }
    }

    /**
     * 提交事务
     */
    public static void commitTransaction() throws SQLException {
        Connection conn = TL.get();
        if (conn != null) {
            conn.commit();
            conn.setAutoCommit(true); // 恢复自动提交模式
        }
    }

    /**
     * 回滚事务
     */
    public static void rollbackTransaction() {
        Connection conn = TL.get();
        if (conn != null) {
            try {
                conn.rollback();
                conn.setAutoCommit(true); // 恢复自动提交模式
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 关闭连接（放回连接池）
     */
    public static void close() {
        Connection conn = TL.get();
        if (conn != null) {
            try {
                if (!conn.getAutoCommit()) {
                    conn.setAutoCommit(true); // 确保恢复自动提交
                }
                conn.close(); // HikariCP 会管理连接的实际关闭/复用
            } catch (SQLException e) {
                e.printStackTrace();
            }
            TL.remove();
        }
    }

    /**
     * 关闭 PreparedStatement 和 ResultSet
     */
    public static void close(PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 关闭所有资源（完整的关闭方法）
     */
    public static void closeAll(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conn != null) {
                // 如果是事务连接，需要从ThreadLocal中移除
                Connection tlConn = TL.get();
                if (conn == tlConn) {
                    if (!conn.getAutoCommit()) {
                        conn.setAutoCommit(true);
                    }
                    TL.remove();
                }
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 关闭连接池（应用关闭时调用）
     */
    public static void shutdownDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            System.out.println("数据库连接池已关闭！");
        }
    }

    /**
     * 获取连接池状态信息
     */
    public static String getPoolStats() {
        if (dataSource == null) {
            return "连接池未初始化";
        }

        return String.format("连接池状态: 总连接数=%d, 空闲连接=%d, 活动连接=%d, 等待连接=%d",
                dataSource.getHikariPoolMXBean().getTotalConnections(),
                dataSource.getHikariPoolMXBean().getIdleConnections(),
                dataSource.getHikariPoolMXBean().getActiveConnections(),
                dataSource.getHikariPoolMXBean().getThreadsAwaitingConnection());
    }
}