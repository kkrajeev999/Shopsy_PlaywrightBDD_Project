package base;


import com.microsoft.playwright.Page;
import io.cucumber.java.Scenario;
import org.testng.asserts.IAssert;
import org.testng.asserts.SoftAssert;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

    public class FailureScreenshotSoftAssert extends SoftAssert {

        private final Supplier<Page> pageSupplier;
        private final Supplier<Scenario> scenarioSupplier;

        private final AtomicInteger failureCount = new AtomicInteger(0);

        public FailureScreenshotSoftAssert(
                Supplier<Page> pageSupplier,
                Supplier<Scenario> scenarioSupplier) {

            this.pageSupplier = pageSupplier;
            this.scenarioSupplier = scenarioSupplier;
        }

        @Override
        public void onAssertFailure(
                IAssert<?> assertCommand,
                AssertionError ex) {

            captureFailureScreenshot(assertCommand, ex);
        }

        private void captureFailureScreenshot(
                IAssert<?> assertCommand,
                AssertionError ex) {

            try {

                Page page = pageSupplier.get();
                Scenario scenario = scenarioSupplier.get();

                if (page == null || page.isClosed() || scenario == null) {
                    System.err.println("Cannot capture failure screenshot: Page or Scenario unavailable.");
                    return;
                }

                Path screenshotDirectory = Paths.get("screenshots");

                Files.createDirectories(screenshotDirectory);

                int failureNumber = failureCount.incrementAndGet();

                String scenarioName = scenario.getName()
                        .replaceAll("[^a-zA-Z0-9]", "_");

                String screenshotName = scenarioName
                        + "_Failure_" + failureNumber + ".png";

                Path screenshotPath = screenshotDirectory.resolve(screenshotName);

                byte[] screenshot = page.screenshot(
                        new Page.ScreenshotOptions()
                                .setPath(screenshotPath)
                                .setFullPage(true)
                );

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure " + failureNumber
                );

                System.out.println("========== ASSERTION FAILURE ==========");
                System.out.println("Failed validation: " + assertCommand);
                System.out.println("Failure reason: " + ex.getMessage());
                System.out.println("Screenshot: " + screenshotPath.toAbsolutePath());

            } catch (Exception e) {

                System.err.println(
                        "Failed to capture assertion screenshot: " + e.getMessage()
                );
            }
        }}
