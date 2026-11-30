
package hooks;

import base.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.AfterAll;
import reporting.ExtentReportManager;
import java.io.IOException;
import java.nio.file.Path;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.Page;
import java.nio.file.Files;
import java.util.Base64;


public class Hooks {
    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp(Scenario scenario) {

        ExtentTest extentTest =
                ExtentReportManager.getExtentReports()
                        .createTest(scenario.getName());

        scenario.getSourceTagNames()
                .forEach(extentTest::assignCategory);

        currentTest.set(extentTest);

        String browserName = System.getProperty("browser", "chromium");

        testContext.setScenario(scenario);

        System.out.println("========== BEFORE HOOK STARTED ==========");
        System.out.println("Browser Name: " + browserName);

        testContext.startBrowser(browserName);

        System.out.println("========== BROWSER STARTED ==========");
    }

    // Collect and report all soft assertion failures
    @After(order = 1)
    public void updateExtentReport(Scenario scenario) throws IOException {
        ExtentTest test = currentTest.get();
        boolean failed = scenario.isFailed();
        AssertionError softAssertionFailure = null;

        try {
            try {
                testContext.assertAll();
            } catch (AssertionError error) {
                failed = true;
                softAssertionFailure = error;
                test.fail(error);
            }

            if (failed) {
                String safeName = scenario.getName()
                        .replaceAll("[^a-zA-Z0-9._-]", "_");

                Path tracePath = Path.of(
                        "reports", "Validation", "traces", safeName + ".zip");

                Page page = testContext.getPage();
                if (page != null && !page.isClosed()) {
                    byte[] screenshot = page.screenshot(
                            new Page.ScreenshotOptions().setFullPage(true));

                    scenario.attach(screenshot, "image/png", "Failure screenshot");

                    test.fail(
                            "Failure screenshot",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(
                                    Base64.getEncoder().encodeToString(screenshot),
                                    "Failure screenshot"
                            ).build()
                    );
                }

                testContext.stopTracing(tracePath);
                scenario.attach(
                        Files.readAllBytes(tracePath),
                        "application/zip",
                        "Playwright trace"
                );
            } else {
                test.pass("Scenario passed");
            }

            if (softAssertionFailure != null) {
                throw softAssertionFailure;
            }
        } finally {
            currentTest.remove();
        }
    }


    // Close browser after screenshot capture
    @After(order = 0)
    public void tearDown() {

        try {
            testContext.closeBrowser();

        } finally {
            System.out.println("========== BROWSER CLOSED ==========");
        }
    }

    @AfterAll
    public static void flushExtentReport() {
        ExtentReportManager.getExtentReports().flush();
    }
}
