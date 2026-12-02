package com.papa.SPACELOGIK.base;
import com.papa.SPACELOGIK.toast.task.ToastTask;
import com.papa.core.util.GeneratorData;
import com.papa.SPACELOGIK.auth.data.AuthData;
import com.papa.SPACELOGIK.auth.task.AuthTask;
import com.papa.SPACELOGIK.config.SPACELOGIKConfig;
import com.papa.core.browser.instance.PlaywrightManager;
import com.papa.core.util.ConsoleMessage;
import com.papa.core.util.ManageErrors;
import com.papa.core.util.TestContext;
import com.papa.core.verification.CustomAssertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;

public class BaseTest {

    protected static String URL;
    protected ConsoleMessage console;
    protected ManageErrors utils;
    protected AuthData authData;
    protected AuthTask authTask;
    protected ManageErrors errors;
    protected CustomAssertions assertion;
    protected SpacelogikDataGenerator data;
    protected ToastTask toast;
    @BeforeEach
    void setUp(TestInfo testInfo) {
        PlaywrightManager.initBrowser();

        URL = SPACELOGIKConfig.getUrl() + "/login";
        console = new ConsoleMessage();
        utils = new ManageErrors();
        authData = new AuthData();
        authTask = new AuthTask();
        errors = new ManageErrors();
        assertion = new CustomAssertions();
        console.messageStartTest(testInfo.getDisplayName());
        toast = new ToastTask();
        long seed = Long.getLong("seed", System.currentTimeMillis());
        TestContext.set(
                String.valueOf(seed),
                testInfo.getTestClass().map(c -> c.getSimpleName()).orElse("?"),
                testInfo.getTestMethod().map(m -> m.getName()).orElse("?"));
        System.out.println("Seed usada: " + seed);
        data = new SpacelogikDataGenerator(new GeneratorData(seed));
    }

    @AfterEach
    void tearDown() {
        console.messageEndTest();
        TestContext.clear();
        PlaywrightManager.quit();
    }
}
