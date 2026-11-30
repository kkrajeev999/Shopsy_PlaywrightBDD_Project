package factory;
import com.microsoft.playwright.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class PlaywrightFactory {


        private Playwright playwright;
        private Browser browser;
        private BrowserContext context;
        private Page page;

        public Page startBrowser(String browserName) {

            playwright = Playwright.create();

            BrowserType.LaunchOptions options =
                    new BrowserType.LaunchOptions().setHeadless(false);

          switch (browserName.toLowerCase()) {

                case "firefox":
                  browser = playwright.firefox().launch(options);
                  break;

                case "webkit":
                    browser = playwright.webkit().launch(options);
                    break;

              case "chromium":
                    browser = playwright.chromium().launch(options);
                    break;
                default:
                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browserName);
            }

            context = browser.newContext();
            context.tracing().start(
                    new Tracing.StartOptions()
                            .setScreenshots(true)
                            .setSnapshots(true)
                            .setSources(true));
            page = context.newPage();

            return page;
        }
    public void stopTracing(Path tracePath) throws IOException {
        Files.createDirectories(tracePath.getParent());
        context.tracing().stop(
                new Tracing.StopOptions().setPath(tracePath));
    }
        public Page getPage() {
            return page;
        }

        public void closeBrowser() {

            if (page != null) {
                context.close();
            }

            if (browser != null) {
                browser.close();
            }

            if (playwright != null) {
                playwright.close();
            }
        }
    }

