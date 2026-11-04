package hooks;

import base.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp() {
        String browserName = System.getProperty("browser" , "chromium");
        System.out.println("========== BEFORE HOOK STARTED ==========");
        System.out.println("Browser Name: " + browserName);
        testContext.startBrowser(browserName);
        System.out.println("========== BROWSER STARTED ==========");
    }

    @After
    public void tearDown() {

        testContext.closeBrowser();

        System.out.println("========== BROWSER CLOSED ==========");
    }
}