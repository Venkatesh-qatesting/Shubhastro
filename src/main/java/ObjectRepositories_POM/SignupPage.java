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

    @FindBy(xpath = "//button[@aria-label='Close']")
    private WebElement closeGenerateKundliPopup;

    // ==================== PAGE ACTIONS ====================

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getProfileIconField() {
		return profileIconField;
	}

	public WebElement getMobileNumberField() {
		return mobileNumberField;
	}

	public WebElement getGetOTPField() {
		return getOTPField;
	}

	public WebElement getEnterOTPField() {
		return enterOTPField;
	}

	public WebElement getCloseGenerateKundliPopup() {
		return closeGenerateKundliPopup;
	}

    public void signup(String mobile, String otp) {
        profileIconField.click();
		mobileNumberField.sendKeys(mobile);
		getOTPField.click();
		enterOTPField.sendKeys(otp);
	}


}
