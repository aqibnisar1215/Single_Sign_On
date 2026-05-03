package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    //Constructor

    public LoginPage(WebDriver driver){
        super(driver);
    }

    // Locators
    private By usernameField = By.id("UserName");
    private By passwordField = By.id("Password");
    private By loginBtn = By.xpath("//button[@class='btn btn-primary']");
    private By validationText = By.id("UserName_validationMessage");

    public void login(String username, String password){
        type(usernameField,username);
        type(passwordField,password);
    }

    // Click Continue button
    public void clickLoginBtn(){
        click(loginBtn);
    }

    // Get Validation Text
    public String getValidationtext(){
        return getText(validationText);
    }
}
