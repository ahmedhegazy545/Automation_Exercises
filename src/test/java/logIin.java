import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;
import java.time.Duration;
@Test
public class logIin {
    WebDriver driver;
    WebDriverWait wait;
    @BeforeTest
    public void setup() {

        driver = new ChromeDriver();
        driver.get("https://automationexercise.com");
        //Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }


    public void signup() {


        driver.findElement(By.xpath("//a[normalize-space()='Signup / Login']")).click();

        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Hegazy");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("maahmed7216655452@gmail.com");
        driver.findElement(By.xpath("//button[normalize-space()='Signup']")).click();

        driver.findElement(By.xpath("//input[@id='id_gender1']")).click();
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Hegazy@545");

        WebElement days = driver.findElement(By.xpath("//select[@id='days']"));
        Select day = new Select(days);
        day.selectByValue("24");
        WebElement months = driver.findElement(By.xpath("//select[@id='months']"));
        Select month = new Select(months);
        month.selectByValue("8");
        WebElement years = driver.findElement(By.xpath("//select[@id='years']"));
        Select year = new Select(years);
        year.selectByValue("2002");
        driver.findElement(By.xpath("//input[@id='newsletter']")).click();
        driver.findElement(By.xpath("//input[@id='optin']")).click();
        driver.findElement(By.id("first_name")).sendKeys("Ahmed");
        driver.findElement(By.id("last_name")).sendKeys("Hegazy");
        driver.findElement(By.id("company")).sendKeys("Atos");
        driver.findElement(By.id("address1")).sendKeys("10th of Ramadan");
        driver.findElement(By.id("address2")).sendKeys("5th district");
        WebElement country = driver.findElement(By.id("country"));
        Select count = new Select(country);
        count.selectByValue("Canada");

        driver.findElement(By.id("state")).sendKeys("Cairo");
        driver.findElement(By.id("city")).sendKeys("Cairo");
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("mobile_number")).sendKeys("01009821795");
        driver.findElement(By.xpath("//button[normalize-space()='Create Account']")).click();
//Hard assertion valid URL
        String expectedUrl = "https://automationexercise.com/account_created";
        String actualUrl = driver.getCurrentUrl();
        //Explecit wait
        wait = new WebDriverWait(driver,(Duration.ofSeconds(30)));
        Assert.assertEquals(actualUrl, expectedUrl, "URL does not match the expected URL after account creation.");
//Soft assertion visible text
        SoftAssert soft = new SoftAssert();
        String ActualCreatedMessage = driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/h2/b")).getText();
        String ExpectedCreatedMessage = "ACCOUNT CREATED!";

        soft.assertEquals(ActualCreatedMessage,ExpectedCreatedMessage, "ACCOUNT CREATED!");
        soft.assertAll();
        driver.manage().window().minimize();
        //driver.quit();
    }

      public void login() {

        driver.findElement(By.xpath("//a[normalize-space()='Signup / Login']")).click();
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("maahmed14785@gmail.com");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Hegazy@545");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
        wait = new WebDriverWait(driver,(Duration.ofSeconds(30)));
        String ecpected_logout_visible = "Logout";
        String actual_logout_visible = driver.findElement(By.xpath("//a[normalize-space()='Logout']")).getText();
     /*Flunet wait*/
          Wait<WebDriver> fluentWait = new FluentWait<>(driver)

                  .withTimeout(Duration.ofSeconds(20))         // Wait up to 20 seconds

                  .pollingEvery(Duration.ofSeconds(2))         // Poll every 2 seconds

                  .ignoring(ElementNotInteractableException.class);
          WebElement button = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Logout']")));
                SoftAssert soft = new SoftAssert();
        soft.assertEquals(actual_logout_visible,ecpected_logout_visible,"Logout is not visible");
        soft.assertAll();
    }
@AfterTest
public void teardown() {
    driver.quit();
}
}
