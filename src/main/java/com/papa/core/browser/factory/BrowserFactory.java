package com.papa.core.browser.factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;
import com.papa.core.config.ConfigReader;

import java.util.List;

public class BrowserFactory {
    private BrowserFactory(){}

    public static Browser getBrowser(Playwright playwright, BrowserType type){
        com.microsoft.playwright.BrowserType.LaunchOptions options = new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(false);
        switch (type) {
            case CHROMIUM:
                if (shouldMaximize()) {
                    options.setArgs(List.of("--start-maximized"));
                }
                return playwright.chromium().launch(options);
            case FIREFOX:
                return playwright.firefox().launch(options);
            case WEBKIT:
                return playwright.webkit().launch(options);
            default:
                throw new IllegalArgumentException("Tipo de navegador no soportado: " + type);
        }
    }
    public static boolean isHeadless() {
        return Boolean.parseBoolean(ConfigReader.getProperty("headless"));
    }

    /** true si la ventana debe maximizarse y el viewport adaptarse a ella. */
    public static boolean shouldMaximize() {
        String value = ConfigReader.getProperty("window.maximize");
        boolean maximize = value == null || Boolean.parseBoolean(value); // por defecto: true
        return maximize && !isHeadless();
    }
}


