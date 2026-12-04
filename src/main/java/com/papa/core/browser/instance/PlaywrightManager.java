package com.papa.core.browser.instance;
import com.microsoft.playwright.*;
import com.papa.core.config.ConfigReader;
import com.papa.core.browser.factory.BrowserFactory;
import com.papa.core.browser.factory.BrowserType;
import com.papa.core.monitoring.BackendMonitor;
import com.papa.core.reporting.AllureMetadata;

public class PlaywrightManager {
    private static final ThreadLocal<Playwright> PLAYWRIGHT_THREAD_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER_THREAD_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT_THREAD_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE_THREAD_LOCAL = new ThreadLocal<>();

    public static void initBrowser(){
        AllureMetadata.write();
        String browserTypeStr = ConfigReader.getProperty("browser");
        if(browserTypeStr == null){
            browserTypeStr = "CHROMIUM";
        }
        BrowserType type = BrowserType.valueOf(browserTypeStr.toUpperCase());

        Playwright playwright = Playwright.create(new Playwright.CreateOptions().setEnv(java.util.Map.of("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD", "1")));
        PLAYWRIGHT_THREAD_LOCAL.set(playwright);
        Browser browser = BrowserFactory.getBrowser(playwright, type);
        BROWSER_THREAD_LOCAL.set(browser);

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();
        if (BrowserFactory.shouldMaximize()) {
            contextOptions.setViewportSize(null); // el viewport sigue al tamaño real de la ventana
        } else {
            int width = Integer.parseInt(ConfigReader.getProperty("viewport.width"));
            int height = Integer.parseInt(ConfigReader.getProperty("viewport.height"));
            contextOptions.setViewportSize(width, height);
        }
        BrowserContext context = browser.newContext(contextOptions);
        CONTEXT_THREAD_LOCAL.set(context);
        if (Boolean.parseBoolean(ConfigReader.getProperty("monitor.backend"))) {
            BackendMonitor.attach(context);
        }
        Page page = context.newPage();
        PAGE_THREAD_LOCAL.set(page);
    }

    public static Page getPage(){
        return PAGE_THREAD_LOCAL.get();
    }
    public static void quit() {
        if (PAGE_THREAD_LOCAL.get() != null) {
            PAGE_THREAD_LOCAL.get().close();
            PAGE_THREAD_LOCAL.remove();
        }
        if (CONTEXT_THREAD_LOCAL.get() != null) {
            CONTEXT_THREAD_LOCAL.get().close();
            CONTEXT_THREAD_LOCAL.remove();
        }
        if (BROWSER_THREAD_LOCAL.get() != null) {
            BROWSER_THREAD_LOCAL.get().close();
            BROWSER_THREAD_LOCAL.remove();
        }
        if (PLAYWRIGHT_THREAD_LOCAL.get() != null) {
            PLAYWRIGHT_THREAD_LOCAL.get().close();
            PLAYWRIGHT_THREAD_LOCAL.remove();
        }
    }
}
