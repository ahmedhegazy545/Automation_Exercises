package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonHelper {
    private static final int waitTime = 10;

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    public static WebElement waitForVisible(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement  findElementByValue(WebDriver driver, String value) {
        return driver.findElement(By.xpath("//*[text()='" + value + "']"));
    }
    public static void sendText(WebDriver driver, By locator, String name) {
        WebElement element = waitForVisible(driver, locator);
        element.clear();
        element.sendKeys(name);
    }
    public static String getText(WebDriver driver, By locator) {
        WebElement element = waitForVisible(driver, locator);
        return element.getText();
    }
    public static void clickElement(WebDriver driver, By locator) {
        WebElement element = waitForClickable(driver, locator);
        element.click();
    }
    public static void sendPassword(WebDriver driver, By locator, String password) {
        WebElement element = waitForVisible(driver, locator);
        element.clear();
        element.sendKeys(password);
    }
    public static void setEmail(WebDriver driver, By locator, String email) {
        WebElement element = waitForVisible(driver, locator);
        element.clear();
        element.sendKeys(email);
    }
    public static void selectFromDropdownByValue(WebDriver driver, By locator, String value) {
        WebElement element = waitForClickable(driver, locator);
        Select select = new Select(element);
        select.selectByValue(value);
    }
    public static void selectFromDropdownByVisibleText(WebDriver driver, By locator, String text) {
        WebElement element = waitForClickable(driver, locator);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }
    public static void selectFromDropdownByIndex(WebDriver driver, By locator, int index) {
        WebElement element = waitForClickable(driver, locator);
        Select select = new Select(element);
        select.selectByIndex(index);
    }
    public static void checkNewsletterAndOffers(WebDriver driver, By newsletterLocator , By offersLocator) {
        WebElement newsletterCheckbox = waitForClickable(driver, newsletterLocator);
        WebElement offersCheckbox = waitForClickable(driver, offersLocator);
        newsletterCheckbox.click();
    }
}
