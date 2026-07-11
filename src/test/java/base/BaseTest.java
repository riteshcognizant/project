package base;

import factory.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
import java.time.Duration;

public class BaseTest {
    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeTest
    @Parameters("browser")
    public void openBrowser(@Optional("chrome") String browser) {
        // ✅ Guard: skip if driver already opened for this thread
        if (DriverFactory.getDriver() != null) {
            log.info("Driver already initialized for thread " + Thread.currentThread().getId() + ", skipping BaseTest init");
            return;
        }

        log.info(">>> Launching " + browser + " on thread: " + Thread.currentThread().getId());
        WebDriver driver = DriverFactory.initDriver(browser);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(ConfigReader.get("url"));
        log.info(browser + " opened successfully");
    }

    public WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    @AfterTest(alwaysRun = true)
    public void closeBrowser() {
        log.info("<<< Closing browser on thread: " + Thread.currentThread().getId());
        DriverFactory.quitDriver();
    }
}