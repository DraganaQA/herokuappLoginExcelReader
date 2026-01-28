package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.ProfilePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;


public class LoginWithExcelTest extends BaseTest{

    @BeforeMethod()
    public void Page(){
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        String loginPageURL = excelReader.getStringData("DataTest",1,2);


        driver.navigate().to(loginPageURL);
        loginPage = new LoginPage();
        profilePage = new ProfilePage();

    }

    @Test(priority = 1)
    public void userCanLoginWithValidCredentials(){
        String validUsername = excelReader.getStringData("DataTest",1,0);
        String validPassword = excelReader.getStringData("DataTest",1, 1);
        String expectedProfilePageURL = excelReader.getStringData("DataTest", 1,3);
        String successfulLoginMessage = excelReader.getStringData("DataTest", 1, 4);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();

        Assert.assertEquals(driver.getCurrentUrl(), expectedProfilePageURL);
        Assert.assertTrue(profilePage.logoutButton.isDisplayed());
        Assert.assertTrue(profilePage.secureAreaMessage.getText().contains(successfulLoginMessage));
    }
    @Test(priority = 2)
    public void userCanNotLoginWithInvalidUsername(){
        String invalidUsername = excelReader.getStringData("DataTest",3,0);
        String validPassword = excelReader.getStringData("DataTest",3,1);
        String expectedURL = excelReader.getStringData("DataTest",1,2);
        String invalidUsernameErrorMessage = excelReader.getStringData("DataTest", 3,4);

        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnLoginButton();


        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.errorMessage.getText().contains(invalidUsernameErrorMessage));

    }
    @Test(priority = 3)
    public void userCanNotLoginWithInvalidPassword(){
        String validUsername = excelReader.getStringData("DataTest",2,0);
        String invalidPassword = excelReader.getStringData("DataTest",2,1);
        String expectedURL = excelReader.getStringData("DataTest",1,2);
        String invalidPasswordErrorMessage = excelReader.getStringData("DataTest", 2, 4);

        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clickOnLoginButton();


        Assert.assertTrue(driver.getCurrentUrl().equals(expectedURL));
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.errorMessage.getText().contains(invalidPasswordErrorMessage));
    }
}
