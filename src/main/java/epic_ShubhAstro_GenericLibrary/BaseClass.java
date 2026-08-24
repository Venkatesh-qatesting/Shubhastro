package epic_ShubhAstro_GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseClass contains all TestNG annotations and browser setup/teardown logic.
 * All test classes should extend this class.
 */
public class BaseClass {

    protected WebDriver driver;
    protected Properties prop;

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("========== Before Suite: Test Suite Started ==========");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("---------- Before Test ----------");
    }

    @BeforeClass
    public void beforeClass() throws IOException {
        // Load properties file
        prop = new Properties();
        FileInputStream fis = new FileInputStream(IPathConstants.PROPERTIES_FILE_PATH);
        prop.load(fis);
        fis.close();
        System.out.println("---------- Properties Loaded ----------");
    }

    @BeforeMethod
    public void beforeMethod() throws InterruptedException {
        String browser = prop.getProperty("browser", "chrome");
        String url = prop.getProperty("url");

        launchBrowser(browser);
        navigateTo(url);
        System.out.println("Browser launched and navigated to: " + url);

        // Wait for page to fully load
        Thread.sleep(5000);
    }

    @AfterMethod
    public void afterMethod() {
        quitBrowser();
    }

    @AfterClass
    public void afterClass() {
        System.out.println("---------- After Class ----------");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("---------- After Test ----------");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("========== After Suite: Test Suite Ended ==========");
    }

    /**
     * Launches the browser based on the browser name parameter.
     * Disables browser notifications and popups.
     * @param browserName - chrome, firefox, or edge
     */
    public void launchBrowser(String browserName) {
        if (browserName == null || browserName.isEmpty()) {
            browserName = "chrome";
        }

        switch (browserName.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                // Disable notifications
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-infobars");
                chromeOptions.addArguments("--start-maximized");
                // Disable notification prompt via preferences
                Map<String, Object> prefs = new HashMap<>();
                prefs.put("profile.default_content_setting_values.notifications", 2);
                chromeOptions.setExperimentalOption("prefs", prefs);
                driver = new ChromeDriver(chromeOptions);
                System.out.println("Chrome launched with notifications disabled.");
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addPreference("dom.webnotifications.enabled", false);
                firefoxOptions.addPreference("dom.push.enabled", false);
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--disable-notifications");
                edgeOptions.addArguments("--disable-popup-blocking");
                Map<String, Object> edgePrefs = new HashMap<>();
                edgePrefs.put("profile.default_content_setting_values.notifications", 2);
                edgeOptions.setExperimentalOption("prefs", edgePrefs);
                driver = new EdgeDriver(edgeOptions);
                break;
            default:
                System.out.println("Invalid browser name. Launching Chrome by default.");
                WebDriverManager.chromedriver().setup();
                ChromeOptions defaultOptions = new ChromeOptions();
                defaultOptions.addArguments("--disable-notifications");
                Map<String, Object> defaultPrefs = new HashMap<>();
                defaultPrefs.put("profile.default_content_setting_values.notifications", 2);
                defaultOptions.setExperimentalOption("prefs", defaultPrefs);
                driver = new ChromeDriver(defaultOptions);
                break;
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IPathConstants.IMPLICIT_WAIT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(IPathConstants.PAGE_LOAD_TIMEOUT));
    }

    /**
     * Navigates to the given URL.
     */
    public void navigateTo(String url) {
        driver.get(url);
    }

    /**
     * Clicks an element using JavaScript (bypasses overlays).
     */
    public void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    /**
     * Closes the current browser window.
     */
    public void closeBrowser() {
        if (driver != null) {
            driver.close();
        }
    }

    /**
     * Quits the entire browser session.
     */
    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
