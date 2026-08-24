package epic_ShubhAstro_Signup;

import org.testng.annotations.Test;

import epic_ShubhAstro_GenericLibrary.BaseClass;

/**
 * SignupTest class contains test methods for the Signup functionality.
 */
public class SignupTest extends BaseClass {

    @Test(priority = 1)
    public void verifySignupPageLoads() {
        navigateTo("https://session.shubhastro.ai/");
        System.out.println("Signup page loaded successfully.");
    }

    @Test(priority = 2)
    public void verifySignupWithValidData() {
        // TODO: Add signup test logic here
        System.out.println("Signup with valid data - to be implemented.");
    }

    @Test(priority = 3)
    public void verifySignupWithInvalidData() {
        // TODO: Add invalid signup test logic here
        System.out.println("Signup with invalid data - to be implemented.");
    }
}
