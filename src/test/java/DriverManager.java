import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.Browser;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import utils.LoadProperties;

import java.time.Duration;

public class DriverManager {
    static WebDriver driver;
    //Get from load properties file
    //static  String browserName = "chrome";
    //static  String URL = "https://automationexercise.com";
    LoadProperties loadProperties;
    static String browserName = LoadProperties.BROWSER;
    static String URL = LoadProperties.URL;

    public static void setDriver() {

        switch (browserName) {
            case "chrome":
                //  System.setProperty("webdriver.chrome.driver", "C:\\Users\\maahmed\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");

                driver = new ChromeDriver();
                break;
            case "firefox":
                //  System.setProperty("webdriver.gecko.driver", "C:\\Users\\maahmed\\Downloads\\geckodriver-v0.33.0-win-aarch64\\geckodriver.exe");
                driver = new FirefoxDriver();
                break;
            case "edge":
                //  System.setProperty("webdriver.edge.driver", "C:\\Users\\maahmed\\Downloads\\edgedriver_win64\\msedgedriver.exe");
                driver = new EdgeDriver();
                break;
            default:
                //  System.out.println("Invalid browser");
                break;
        }

        driver.get(URL);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    static public WebDriver getDriver() {
        if (driver == null) {
            setDriver();
        }
        return driver;
    }
    public static void close() {

            driver.close();
        }
    }

