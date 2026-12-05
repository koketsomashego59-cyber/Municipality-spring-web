/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JDBC;

/**
 *
 * @author koket
 */

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class municipalSystem {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/municipalsystem?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USERNAME = "root";
    private static final String DEFAULT_PASSWORD = "2005";

    private static volatile DataSource dataSource;

    private municipalSystem() {
    }

    /** Called by Spring at startup so JDBC uses the active DataSource (MySQL or H2). */
    public static void setDataSource(DataSource springDataSource) {
        dataSource = springDataSource;
    }

    public static Connection getConnection() throws SQLException {
        DataSource ds = dataSource;
        if (ds != null) {
            return ds.getConnection();
        }
        return DriverManager.getConnection(resolveUrl(), resolveUsername(), resolvePassword());
    }

    private static String resolveUrl() {
        return resolveSetting("DB_URL", "spring.datasource.url", DEFAULT_URL);
    }

    private static String resolveUsername() {
        return resolveSetting("DB_USERNAME", "spring.datasource.username", DEFAULT_USERNAME);
    }

    private static String resolvePassword() {
        return resolveSetting("DB_PASSWORD", "spring.datasource.password", DEFAULT_PASSWORD);
    }

    private static String resolveSetting(String envKey, String propKey, String fallback) {
        String envVal = System.getenv(envKey);
        if (envVal != null && !envVal.isBlank()) {
            return envVal;
        }
        try (InputStream in = municipalSystem.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (in != null) {
                Properties props = new Properties();
                props.load(in);
                String propVal = props.getProperty(propKey);
                if (propVal != null && !propVal.contains("${")) {
                    return propVal;
                }
            }
        } catch (IOException ignored) {
            // Fall back to default connection setting when properties cannot be read.
        }
        return fallback;
    }
}
