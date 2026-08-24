package ObjectRepositories_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * SignupPage - Page Object Model for the Signup page.
 * Add locators and page actions for https://session.shubhastro.ai/
 */
public class SignupPage {

    private WebDriver driver;

    // ==================== CONSTRUCTOR ====================

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ==================== WEB ELEMENTS ====================

    // TODO: Update locators based on actual page elements

    @FindBy(xpath = "//div/button[@aria-label='Log in']")
    private WebElement profileIconField;

    @FindBy(xpath = "//input[@placeholder='Enter mobile number']")
    private WebElement mobileNumberField;

    @FindBy(xpath = "//button[contains(text(), 'Claim ₹250 Now')]")
    private WebElement getOTPField;

    @FindBy(xpath = "//input[contains(@class, '_otpHiddenInput')]")
    private WebElement enterOTPField;

    // ==================== PAGE ACTIONS ====================

   

    public void signup(String username, String email, String password) {
        enterUsername(username);
        enterEmail(email);
        enterPassword(password);
        clickSignupButton();
    }
}
