package com.mycompany.baitap1.murach.data;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBUtil {
    private static volatile EntityManagerFactory emf;

    public static EntityManagerFactory getEmFactory() {
        if (emf == null) {
            synchronized (DBUtil.class) {
                if (emf == null) {
                    emf = buildEntityManagerFactory();
                }
            }
        }
        return emf;
    }

    private static EntityManagerFactory buildEntityManagerFactory() {
        Map<String, String> props = new HashMap<>();

        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");
        String databaseUrl = System.getenv("DATABASE_URL");

        if (dbUrl != null && !dbUrl.isBlank()) {
            props.put("jakarta.persistence.jdbc.url", dbUrl.trim());
            if (dbUser != null && !dbUser.isBlank()) {
                props.put("jakarta.persistence.jdbc.user", dbUser.trim());
            }
            if (dbPassword != null) {
                props.put("jakarta.persistence.jdbc.password", dbPassword);
            }
        } else if (databaseUrl != null && !databaseUrl.isBlank()) {
            applyDatabaseUrl(databaseUrl.trim(), props);
        }

        if (props.isEmpty()) {
            return Persistence.createEntityManagerFactory("emailListPU");
        }
        return Persistence.createEntityManagerFactory("emailListPU", props);
    }

    private static void applyDatabaseUrl(String databaseUrl, Map<String, String> props) {
        if (databaseUrl.startsWith("jdbc:")) {
            props.put("jakarta.persistence.jdbc.url", databaseUrl);
            return;
        }
        try {
            URI uri = new URI(databaseUrl);
            String host = uri.getHost();
            int port = (uri.getPort() > 0) ? uri.getPort() : 5432;
            String path = uri.getPath();
            String query = uri.getQuery();

            StringBuilder jdbcUrl = new StringBuilder("jdbc:postgresql://")
                    .append(host)
                    .append(":")
                    .append(port)
                    .append(path);
            if (query != null && !query.isBlank()) {
                jdbcUrl.append("?").append(query);
            }
            props.put("jakarta.persistence.jdbc.url", jdbcUrl.toString());

            String userInfo = uri.getRawUserInfo();
            if (userInfo != null && !userInfo.isBlank()) {
                String[] parts = userInfo.split(":", 2);
                props.put("jakarta.persistence.jdbc.user",
                        URLDecoder.decode(parts[0], StandardCharsets.UTF_8));
                if (parts.length > 1) {
                    props.put("jakarta.persistence.jdbc.password",
                            URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid DATABASE_URL: " + e.getMessage());
        }
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
