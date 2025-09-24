import org.testng.annotations.*;
import pages.HomePage;
import pages.SignInPage;
import pages.SignupPage;
import utils.Global;

class SignIn extends BaseClass {
    HomePage Home;
    SignInPage signin;

    @BeforeTest
    public void setup() {
        Home = new HomePage(DriverManager.getDriver());
        signin = new SignInPage(DriverManager.getDriver());
        Global global=Global.getInstance();
    }

    @Test
    public void signInTest() {

        Home.clickOnSignupLoginLink();
        signin.clickOnLogOutButton();
        signin.enterEmail()
          .enterPassword()
             .clickOnLoginButton();

    }

}