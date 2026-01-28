package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProfilePage extends BaseTest {

    public ProfilePage(){
        PageFactory.initElements(driver,this);
    }


    @FindBy(className = "radius")
    public WebElement logoutButton;

    @FindBy(id = "flash")
    public WebElement secureAreaMessage;


    //----------------------------------

    public void clickOnLogoutButton(){
        clickOnLogoutButton();
    }



}
