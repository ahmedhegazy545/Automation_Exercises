import org.testng.annotations.*;

public class BaseClass {
    @BeforeTest
    public void setup()
    {
        DriverManager.setDriver();
    }
    @AfterTest
    public void tearDown()
    {
      //  DriverManager.close();
    }
}
