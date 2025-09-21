package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage {
    WebDriver driver;
    By loginWithEmail= By.xpath("//input[@data-qa='login-email']");
    By loginWithPassword= By.xpath("//input[@placeholder='Password']");
    By loginButton= By.xpath("//button[normalize-space()='Login']");
    public SignInPage(WebDriver driver)
    {
        this.driver=driver;
    }
    public SignInPage enterEmail(String email)
    {
        driver.findElement(loginWithEmail).sendKeys(email);
        return this;
    }
    public SignInPage enterPassword(String password)
    {
        driver.findElement(loginWithPassword).sendKeys(password);
        return this;
    }
    public SignInPage clickOnLoginButton()
    {
        driver.findElement(loginButton).click();
        return this;
    }

}
