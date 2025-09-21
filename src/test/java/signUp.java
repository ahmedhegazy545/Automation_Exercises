import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupPage;

import java.time.Duration;

class SignUp extends BaseClass {

    HomePage Home;
    SignupPage signup;
    WebDriver wait;

    @BeforeTest
    public void setup() {
        Home = new HomePage(DriverManager.getDriver());
        signup = new SignupPage(DriverManager.getDriver());

    }

    @Test(testName = "Signup",groups = "Regression", priority = 1)
    public void signUpHappyPath() {
        Home.clickOnSignupLoginLink();

        signup.enterName("Mahmoud");

                signup.enterEmail("Maa@gmail.com")
                .clickOnSignUpButton()
                .chooseGender()
                .enterPassword("Hegazy@545")
                .selectDay("10")
                .selectMonth("May")
                .selectYear("1995")
                .signUpForOurNewsletter()
                .receiveSpecialOffersFromOurPartners()
                .enterFirstName("mahmoud")
                .enterLastName("Hegazy")
                .enterCompany("ABC")
                .enterAddress1("123 Street")
                .enterAddress2("Apt 4B")
                .selectCountry("Canada")
                .enterState("Ontario")
                .enterCity("Toronto")
                .enterZipcode("M4B1B3")
                .enterMobileNumber("1234567890")
                .clickOnCreateAccountButton();

    }
    @AfterTest
    public void tearDown() {
        DriverManager.driver.manage().window().minimize();
        // DriverManager.quitDriver();
    }
}