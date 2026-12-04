package com.papa.core.reporting;

import com.papa.core.config.ConfigReader;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;

public class AllureMetadata {
    private static final AtomicBoolean WRITTEN = new AtomicBoolean(false);

    private AllureMetadata() {}

    /** Escribe environment.properties y executor.json una sola vez por corrida. */
    public static void write() {
        if (!WRITTEN.compareAndSet(false, true)) return;

        Path dir = Path.of(System.getProperty("allure.results.directory", "target/allure-results"));
        try {
            Files.createDirectories(dir);
            writeEnvironment(dir.resolve("environment.properties"));
            writeExecutor(dir.resolve("executor.json"));
        } catch (IOException e) {
            System.err.println("No se pudo escribir la metadata de Allure: " + e.getMessage());
        }
    }

    private static void writeEnvironment(Path file) throws IOException {
        Properties env = new Properties();
        env.setProperty("Browser", valueOr(ConfigReader.getProperty("browser"), "CHROMIUM"));
        env.setProperty("Headless", valueOr(ConfigReader.getProperty("headless"), "false"));
        env.setProperty("OS", System.getProperty("os.name"));
        env.setProperty("Java", System.getProperty("java.version"));
        // Agregá acá las claves de tu config que quieras ver, por ejemplo:
        // env.setProperty("Base URL", ConfigReader.getProperty("base.url"));

        try (OutputStream out = Files.newOutputStream(file)) {
            env.store(out, null);
        }
    }

    private static void writeExecutor(Path file) throws IOException {
        String user = System.getProperty("user.name");
        String json = String.format(
                "{\"name\":\"%s\",\"type\":\"local\",\"buildName\":\"Ejecucion de %s\",\"reportName\":\"Pineapple Automation\"}",
                escape(user), escape(user));
        Files.writeString(file, json, StandardCharsets.UTF_8);
    }

    private static String valueOr(String value, String fallback) {
        return value == null ? fallback : value;
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}