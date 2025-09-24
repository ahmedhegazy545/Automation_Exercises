package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.CommonHelper;
import utils.Global;

public class SignInPage {
    WebDriver driver;
    Global global;
    By loginWithEmail= By.xpath("//input[@data-qa='login-email']");
    By loginWithPassword= By.xpath("//input[@placeholder='Password']");
    By loginButton= By.xpath("//button[normalize-space()='Login']");
    By logOutButton = By.xpath("//a[normalize-space()='Logout']");
    public SignInPage(WebDriver driver)
    {
        this.driver=driver;
        global= Global.getInstance();
    }
    public SignInPage enterEmail()
    {
//driver.findElement(loginWithEmail).sendKeys(global.getEmail());
        CommonHelper.sendText(driver,loginWithEmail,global.getEmail());
        return this;
    }
    public SignInPage enterPassword()
    {
        CommonHelper.sendPassword(driver,loginWithPassword,global.getPassword());
        return this;
    }
    public SignInPage clickOnLoginButton()
    {
        CommonHelper.clickElement(driver,loginButton);
        return this;
    }
    public SignInPage clickOnLogOutButton() {
        CommonHelper.clickElement(driver, logOutButton);
        return this;
    }

}
