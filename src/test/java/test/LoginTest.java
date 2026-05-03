package test;

import base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataProviders;

public class LoginTest extends BaseTest {
    @Test(
            dataProvider = "validloginData",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify that user can successfully log in with valid credentials")

    public void verifyValidLogin(String username, String password, String expected) {

        // Initialize Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Step 1: Perform login
        test.info("Entering valid username and password");
        loginPage.login(username, password);

        test.info("Click on the Login Button");
        //Step 2 : Click Login
        loginPage.clickLoginBtn();

        String actualTitle = driver.getTitle();

        test.info("Validating redirection to Dashboard page");
        //Assert
        Assert.assertTrue(actualTitle.contains(expected));

    }

    @Test(
            dataProvider = "invalidlogindata",
            dataProviderClass = DataProviders.class,
            priority = 2,
            description = "Verify that user cannot log in with invalid credentials"
    )
    public void verifyInvalidLogin(String username, String password,String expected) {

        // Initialize Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Step 1: Perform login
        test.info("Entering invalid username or password");
        loginPage.login(username, password);

        // Step 2 : Click Login button
        test.info("Click on the Login Button");
        loginPage.clickLoginBtn();

        String actualText = driver.getTitle();

        // Switch & Validate
        switch (expected){
            case "Your account is secure":
                test.info("Validating that user is NOT redirected to Dashboard");
                Assert.assertTrue(actualText.contains(expected),
                        "Login succeeded unexpectedly: User was redirected to the Dashboard with invalid credentials."
                );
                break;

            case "is required":
                test.info("Validating that user is NOT redirected to Dashboard");
                String validationText = loginPage.getValidationtext();
                Assert.assertTrue(validationText.contains(expected),"Login succeeded unexpectedly: " +
                        "User was redirected to the Dashboard with invalid credentials.");
                break;
        }
    }
}
