package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.util.Map;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver initDriver(String browser) {
        WebDriver driver;

        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions co = new ChromeOptions();
                co.setExperimentalOption("prefs",
                        Map.of("profile.default_content_setting_values.geolocation", 2));
                co.addArguments("--disable-notifications");
                driver = new ChromeDriver(co);
                break;

            case "edge":
                System.setProperty(
                        "webdriver.edge.driver",
                        "C:\\Users\\2497871\\Downloads\\edgedriver_win64\\msedgedriver.exe"
                );

                EdgeOptions eo = new EdgeOptions();
                eo.addArguments("--disable-notifications");

                driver = new EdgeDriver(eo);
                break;

            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        tlDriver.set(driver);
        return getDriver();
    }

    public static synchronized WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.quit();
            tlDriver.remove();  // ← Critical
        }
    }
}