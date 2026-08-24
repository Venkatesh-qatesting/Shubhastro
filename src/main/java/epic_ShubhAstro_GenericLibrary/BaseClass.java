package epic_ShubhAstro_GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * BaseClass contains all TestNG annotations and browser setup/teardown logic.
 * All test classes should extend this class.
 */
public class BaseClass {

    protected WebDriver driver;

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("========== Before Suite: Test Suite Started ==========");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("---------- Before Test ----------");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("---------- Before Class ----------");
    }

    @Parameters({"browser"})
    @BeforeMethod
    public void beforeMethod(String browser) {
        launchBrowser(browser);
    }

    @AfterMethod
    public void afterMethod() {
        closeBrowser();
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
     * @param browserName - chrome, firefox, or edge
     */
    public void launchBrowser(String browserName) {
        if (browserName == null || browserName.isEmpty()) {
            browserName = "chrome";
        }

        switch (browserName.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                System.out.println("Invalid browser name. Launching Chrome by default.");
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    /**
     * Navigates to the given URL.
     * @param url - the URL to navigate to
     */
    public void navigateTo(String url) {
        driver.get(url);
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
        }
    }
}
