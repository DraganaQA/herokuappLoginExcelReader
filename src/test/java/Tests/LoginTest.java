package Tests;

import Base.BaseTest;
import Base.ExcelReader;
import Pages.LoginPage;
import Pages.ProfilePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void PageSetUp() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/login");

        loginPage = new LoginPage();
        profilePage = new ProfilePage();

    }


    @Test
    public void userCanLogin(){
        String username = "tomsmith";
        String password = "SuperSecretPassword!";
        String expectedURL = "https://the-internet.herokuapp.com/secure";

        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
        loginPage.clickOnLoginButton();
        Assert.assertTrue(profilePage.logoutButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);
        Assert.assertTrue(profilePage.secureAreaMessage.getText().contains("You logged into a secure area"));
    }



}
