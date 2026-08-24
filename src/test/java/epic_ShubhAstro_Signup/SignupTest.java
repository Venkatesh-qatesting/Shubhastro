package epic_ShubhAstro_Signup;

import org.testng.Assert;
import org.testng.annotations.Test;

import ObjectRepositories_POM.SignupPage;
import epic_ShubhAstro_GenericLibrary.BaseClass;

/**
 * SignupTest class contains test methods for the Signup functionality.
 * Extends BaseClass which handles browser launch and URL navigation in @BeforeMethod.
 */
public class SignupTest extends BaseClass {

    @Test(priority = 1)
    public void verifySignupPageLoads() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(driver.getCurrentUrl().contains("shubhastro"), "ShubhAstro page did not load!");
        System.out.println("Signup page loaded successfully.");
    }

    @Test(priority = 2)
    public void verifySignupWithMobileNumber() throws InterruptedException {
        SignupPage signupPage = new SignupPage(driver);

        // Step 1: Click on Profile/Login icon
        signupPage.getProfileIconField().click();
        System.out.println("Clicked on Login/Profile icon.");

        Thread.sleep(2000); // Wait for modal to appear

        // Step 2: Enter mobile number
        signupPage.getMobileNumberField().sendKeys("9876543210");
        System.out.println("Entered mobile number.");

        // Step 3: Click on Get OTP button
        signupPage.getGetOTPField().click();
        System.out.println("Clicked on Get OTP button.");

        Thread.sleep(3000); // Wait for OTP screen

        // Step 4: Enter OTP (for testing purposes)
        signupPage.getEnterOTPField().sendKeys("123456");
        System.out.println("Entered OTP.");

        Thread.sleep(2000);

        // Step 5: Close Generate Kundli popup and start Create Profile
        signupPage.getCloseGenerateKundliPopup().click();
        System.out.println("Closed Generate Kundli popup. Create Profile process started.");

        Thread.sleep(2000);
        System.out.println("Signup flow completed - Create Profile page should be visible.");
    }

    @Test(priority = 3)
    public void verifyLoginIconIsDisplayed() {
        SignupPage signupPage = new SignupPage(driver);

        Assert.assertTrue(signupPage.getProfileIconField().isDisplayed(),
                "Profile/Login icon is not displayed on the page!");
        System.out.println("Profile/Login icon is visible on the page.");
    }
}
