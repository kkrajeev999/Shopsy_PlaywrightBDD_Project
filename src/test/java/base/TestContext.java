package base;

import com.microsoft.playwright.Page;
import factory.PlaywrightFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Properties;
import org.testng.asserts.SoftAssert;
import io.cucumber.java.Scenario;


public class TestContext {

    private final PlaywrightFactory playwrightFactory = new PlaywrightFactory();
    private final Properties configProperties = new Properties();
    private Scenario scenario;

    private final SoftAssert softAssert =
            new FailureScreenshotSoftAssert(
                    this::getPage,
                    () -> scenario);

    public TestContext() {
        try (InputStream inputStream =
                     getClass().getClassLoader().getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("config.properties file not found");
            }

            configProperties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public Page startBrowser(String browserName) {
        return playwrightFactory.startBrowser(browserName);
    }

    public Page getPage() {


        return playwrightFactory.getPage();


    }

    public String getBaseUrl() {
        String baseUrl = configProperties.getProperty("baseUrl");

        if (baseUrl == null || baseUrl.isBlank()) {
            throw new RuntimeException("baseUrl is missing in config.properties");
        }

        return baseUrl;
    }

    public void closeBrowser() {
        playwrightFactory.closeBrowser();
    }

    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    public void stopTracing(Path tracePath) throws IOException {
        playwrightFactory.stopTracing(tracePath);
    }

    public void assertAll() {
        softAssert.assertAll();
    }



    public SoftAssert getSoftAssert() {
        return softAssert;
    }
    }

