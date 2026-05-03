package test;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataProviders;

public class Login_Test_Excel extends BaseTest {

    @Test(
            dataProvider = "valid_login_excel_data",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify that user can successfully log in with valid credentials")

    public void verifyValidLogin(String username, String password, String expected) {

        // Initialize Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Step 1: Perform login
        loginPage.login(username, password);

        //Step 2 : Click Login
        loginPage.clickLoginBtn();

        String actualTitle = driver.getTitle();
        //Assert
        Assert.assertTrue(actualTitle.contains(expected));

        System.out.println(username+" : "+password+" "+ expected+" : "+actualTitle);

    }
}
