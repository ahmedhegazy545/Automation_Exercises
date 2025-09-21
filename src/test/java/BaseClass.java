import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {
    @BeforeTest
    public void setup()
    {
        DriverManager.setDriver();
    }
    @AfterTest
    public void tearDown()
    {

       // DriverManager.quitDriver();
    }
}
