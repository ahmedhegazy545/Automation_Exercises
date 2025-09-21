package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
        WebDriver driver;
        By signupLoginLink= By.xpath("//a[normalize-space()='Signup / Login']");
public HomePage(WebDriver driver)
        {
            this.driver=driver;
        }
        public void clickOnSignupLoginLink()
        {
            driver.findElement(signupLoginLink).click();
        }
}
