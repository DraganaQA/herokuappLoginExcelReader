package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage extends BaseTest {

    public LoginPage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "username")
    WebElement usernameField;

    @FindBy(id = "password")
    WebElement passwordField;

    @FindBy(className = "radius")
    WebElement loginButton;

    @FindBy(id = "flash")
    public WebElement errorMessage;

    //------------------------------------------------

    public void inputUsername(String username){
        //usernameField.clear();
        usernameField.sendKeys(username);
    }
    public void inputPassword(String password){
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    public void clickOnLoginButton(){
        loginButton.click();
    }




}
