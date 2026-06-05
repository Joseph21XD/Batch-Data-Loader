package com.enigma.dbConnectionManager;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import org.apache.log4j.Logger;

import com.enigma.boUtilities.Config;

public class DBConnectionManager {

    private static final Logger logger = Logger.getLogger(DBConnectionManager.class.getName());
    private static final HikariDataSource dataSource;

    static {
        logger.info("Initializing HikariCP DataSource...");
        Config.load();

        try {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(getURL());
            config.setUsername(Config.DB_USERNAME);
            config.setPassword(Config.DB_PASSWORD);

            // Opciones del pool
            config.setMinimumIdle(3);
            config.setMaximumPoolSize(50);
            config.setIdleTimeout(30000);          // 30 segundos
            config.setConnectionTimeout(30000);    // 30 segundos
            config.setPoolName("enigma-Pool");

            // Opcional: especificar el driver si no lo detecta automáticamente
            config.setDriverClassName("oracle.jdbc.OracleDriver");

            dataSource = new HikariDataSource(config);
            logger.info("HikariCP DataSource initialized.");
        } catch (Exception e) {
            logger.error("Error initializing HikariCP DataSource: " + e.getMessage(), e);
            throw new RuntimeException("Failed to initialize DB connection pool", e);
        }
    }

    private static String getURL() {
        String host = Config.DB_HOST;
        String port = Config.DB_PUERTO;
        String db = Config.DB_INSTANCIA;

        String env = System.getenv("PROD");
        boolean isProd = "SI".equalsIgnoreCase(env);

        if (isProd) {
            logger.info("Running in PROD environment");
            return "jdbc:oracle:thin:@" + host + ":" + port + "/" + db; // SERVICE_NAME
        } else {
            logger.info("Running in DEV/QA environment");
            return "jdbc:oracle:thin:@" + host + ":" + port + ":" + db; // SID
        }
    }

    public static Connection getConnection() throws SQLException {
        logger.debug("Requesting new connection from HikariCP pool...");
        return dataSource.getConnection();
    }

    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();  // Devuelve la conexión al pool
                logger.info("Connection returned to pool.");
            }
        } catch (SQLException e) {
            logger.error("Error closing connection", e);
            throw new RuntimeException("Failed to close DB connection", e);
        }
    }

    public static void shutdown() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            logger.info("HikariCP DataSource shut down.");
        }
    }
}
