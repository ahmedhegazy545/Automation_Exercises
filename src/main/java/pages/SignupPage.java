package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class SignupPage {
    WebDriver driver;
    By EnterName = By.xpath("//input[@placeholder='Name']");

    By EnterEmail = By.xpath("//input[@data-qa='signup-email']");


    By SignUpButton = By.xpath("//button[normalize-space()='Signup']");

    By ChooseGender = By.xpath("//input[@id='id_gender1']");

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

    }
    public void enterName(String name)
    {
        driver.findElement(EnterName).sendKeys(name);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
//    public SignupPage enterName(String name)
//    {
//        driver.findElement(EnterName).sendKeys(name);
//        return this;
//    }
    public SignupPage enterEmail(String email) {
        driver.findElement(EnterEmail).sendKeys(email);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        return this;
    }
    public SignupPage clickOnSignUpButton() {
        driver.findElement(SignUpButton).click();
        return this;
    }
    public SignupPage chooseGender() {
        driver.findElement(ChooseGender).click();
        return this;
    }
    public SignupPage enterPassword(String password) {
        driver.findElement(EnterPassword).sendKeys(password);
        return this;
    }
    public SignupPage selectDay(String day) {
        WebElement days = driver.findElement(SelectDay);
        Select selectDay = new Select(days);
        selectDay.selectByValue(day);
        return this;
    }
    public SignupPage selectMonth(String month) {
        WebElement months = driver.findElement(SelectMonth);
        Select selectMonth = new Select(months);
        selectMonth.selectByValue("8");
        return this;
    }
    public SignupPage selectYear(String year) {
        WebElement years = driver.findElement(SelectYear);
        Select selectYear = new Select(years);
        selectYear.selectByValue("2002");
        return this;
    }
    public SignupPage signUpForOurNewsletter() {
        driver.findElement(getSignUpForOurNewsletter).click();
        return this;
    }
    public SignupPage receiveSpecialOffersFromOurPartners() {
        driver.findElement(getReceiveSpecialOffersFromOurPartners).click();
        return this;
    }
    public SignupPage enterFirstName(String firstName) {
        driver.findElement(FirstName).sendKeys(firstName);
        return this;
    }
    public SignupPage enterLastName(String lastName) {
        driver.findElement(LastName).sendKeys(lastName);
        return this;
    }
    public SignupPage enterCompany(String company) {
        driver.findElement(Company).sendKeys(company);
        return this;
    }
    public SignupPage enterAddress1(String address1) {
        driver.findElement(Address1).sendKeys(address1);
        return this;
    }
    public SignupPage enterAddress2(String address2) {
        driver.findElement(Address2).sendKeys(address2);
        return this;
    }
    public SignupPage selectCountry(String countryName) {
        WebElement country = driver.findElement(Country);
        Select selectCountry = new Select(country);
        selectCountry.selectByValue(countryName);
        return this;
    }
    public SignupPage enterState(String state) {
        driver.findElement(State).sendKeys(state);
        return this;
    }
    public SignupPage enterCity(String city) {
        driver.findElement(City).sendKeys(city);
        return this;
    }
    public SignupPage enterZipcode(String zipcode) {
        driver.findElement(Zipcode).sendKeys(zipcode);
        return this;
    }
    public SignupPage enterMobileNumber(String mobileNumber) {
        driver.findElement(MobileNumber).sendKeys(mobileNumber);
        return this;
    }
    public SignupPage clickOnCreateAccountButton() {
        driver.findElement(CreateAccountButton).click();
        return this;
    }
}
