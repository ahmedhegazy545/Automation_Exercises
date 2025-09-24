import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pages.HomePage;
import pages.SignupPage;
import utils.Global;
import utils.RandomSource;

class SignUp extends BaseClass {

    HomePage Home;
    SignupPage signup;
    Global global;
    WebDriver wait;

    @BeforeTest
    public void setup() {
        Home = new HomePage(DriverManager.getDriver());
        signup = new SignupPage(DriverManager.getDriver());
        global=Global.getInstance();
    }

    @Test(testName = "Signup",groups = "Regression", priority = 1)
    public void signUpHappyPath() {
        Home.clickOnSignupLoginLink();

        signup.enterName()

                .enterEmail()
                .clickOnSignUpButton()
                .chooseGender()
                .enterPassword()
                .selectDay("10")
                .selectMonth("May")
                .selectYear("1995")
                .signUpForOurNewsletterSpecialOffers()
                .enterFirstName()
                .enterLastName(RandomSource.fakerLastName())
                .enterCompany("ABC")
                .enterAddress1("123 Street")
                .enterAddress2("Apt 4B")
                .selectCountry("Canada")
                .enterState("Ontario")
                .enterCity("Toronto")
                .enterZipcode("M4B1B3")
                .enterMobileNumber()
                .clickOnCreateAccountButton();

    }

}