package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
//import utils.CommonAssertion;
import utils.CommonHelper;
import utils.Global;

import java.time.Duration;

public class SignupPage {
    WebDriver driver;
    Global global;
    By EnterName = By.xpath("//input[@placeholder='Name']");

    By EnterEmail = By.xpath("//input[@data-qa='signup-email']");


    By SignUpButton = By.xpath("//button[normalize-space()='Signup']");

    By ChooseGender1 = By.xpath("//input[@id='id_gender1']");

    By ChooseGender2 = By.xpath("//input[@id='id_gender2']");

    By EnterPassword = By.xpath("//input[@id='password']");

    By SelectDay = By.xpath("//select[@id='days']");
//    Select day = new Select((WebElement) SelectDay);
//    day.selectByValue("24");
    By SelectMonth = By.xpath("//select[@id='months']");

    By SelectYear = By.xpath("//select[@id='years']");

    By getSignUpForOurNewsletter = By.xpath("//input[@id='newsletter']");

    By getReceiveSpecialOffersFromOurPartners = By.xpath("//input[@id='optin']");

    By FirstName = By.id("first_name");

    By LastName = By.id("last_name");

    By Company = By.id("company");

    By Address1 = By.id("address1");

    By Address2 = By.id("address2");

    By Country = By.id("country");

    By State = By.id("state");

    By City = By.id("city");

    By Zipcode = By.id("zipcode");

    By MobileNumber = By.id("mobile_number");

    By CreateAccountButton = By.xpath("//button[normalize-space()='Create Account']");


    public SignupPage(WebDriver driver)
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        this.driver=driver;
        global = Global.getInstance();

    }

    public SignupPage enterName()
    {
        global.setName();
        CommonHelper.sendText(driver, EnterName, global.getName());
        return this;
    }
    public SignupPage enterEmail() {
        global.setEmail();
        CommonHelper.sendText(driver, EnterEmail, global.getEmail());
        return this;
    }
    public SignupPage clickOnSignUpButton() {
        CommonHelper.clickElement(driver, SignUpButton);
        return this;
    }
    public SignupPage chooseGender() {
        CommonHelper.clickElement(driver, ChooseGender1);
        return this;
    }
    public SignupPage enterPassword() {
        global.setPassword();
        CommonHelper.sendPassword(driver, EnterPassword, global.getPassword());
        return this;
    }
    public SignupPage selectDay(String day) {

        CommonHelper.selectFromDropdownByValue(driver, SelectDay, day);
        return this;
    }
    public SignupPage selectMonth(String month) {
        CommonHelper.selectFromDropdownByVisibleText(driver, SelectMonth, month);
        return this;
    }
    public SignupPage selectYear(String year) {
        CommonHelper.selectFromDropdownByValue(driver, SelectYear, year);
        return this;
    }
    public SignupPage signUpForOurNewsletterSpecialOffers () {
        driver.findElement(getSignUpForOurNewsletter).click();
        CommonHelper.checkNewsletterAndOffers(driver, getSignUpForOurNewsletter, getReceiveSpecialOffersFromOurPartners);
        return this;
    }
//    public SignupPage receiveSpecialOffersFromOurPartners() {
//        driver.findElement(getReceiveSpecialOffersFromOurPartners).click();
//        return this;
//    }
    public SignupPage enterFirstName() {
        CommonHelper.sendText(driver,FirstName,global.getName());
        return this;
    }
    public SignupPage enterLastName(String lastName) {
        CommonHelper.sendText(driver,LastName,lastName);
        return this;
    }
    public SignupPage enterCompany(String company) {
        CommonHelper.sendText(driver,Company,company);
        return this;
    }
    public SignupPage enterAddress1(String address1) {
        CommonHelper.sendText(driver,Address1,address1);
        return this;
    }
    public SignupPage enterAddress2(String address2) {
        CommonHelper.sendText(driver,Address2,address2);
        return this;
    }
    public SignupPage selectCountry(String countryName) {
        CommonHelper.selectFromDropdownByValue(driver, Country, countryName);
        return this;
    }
    public SignupPage enterState(String state) {
        driver.findElement(State).sendKeys(state);
        CommonHelper.sendText(driver,State,state);
        return this;
    }
    public SignupPage enterCity(String city) {
        CommonHelper.sendText(driver,City,city);
        return this;
    }
    public SignupPage enterZipcode(String zipcode) {
        CommonHelper.sendText(driver,Zipcode,zipcode);
        return this;
    }
    public SignupPage enterMobileNumber() {
        global.setMobileNumber();
        CommonHelper.sendText(driver,MobileNumber,global.getMobileNumber());
        return this;
    }
    public SignupPage clickOnCreateAccountButton() {
        CommonHelper.clickElement(driver, CreateAccountButton);
       // CommonAssertion.assertCurrentUrl(driver, "https://automationexercise.com/account_created");
        return this;
    }

}
