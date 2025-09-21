import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignInPage;
import pages.SignupPage;

 class SignIn extends BaseClass {
    HomePage Home;
    SignInPage signin;

    @BeforeTest

    public void setup() {
        Home = new HomePage(DriverManager.getDriver());
        signin = new SignInPage(DriverManager.getDriver());
    }

    @Test
    public void signInTest() {
        Home.clickOnSignupLoginLink();
        signin.enterEmail("maahmed14785@gmail.com").enterPassword("Hegazy@545").clickOnLoginButton();

    }
}