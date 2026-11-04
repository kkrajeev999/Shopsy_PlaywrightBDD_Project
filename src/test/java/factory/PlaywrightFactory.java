package factory;
import com.microsoft.playwright.*;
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
            page = context.newPage();

            return page;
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

