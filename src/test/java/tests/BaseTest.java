
package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
// oprn the url max the screen on chrome browser
    @BeforeMethod
    public void setUp() {
    	WebDriverManager.chromedriver().clearResolutionCache().setup();
    	driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
        driver.get("http://jupiter.cloud.planittesting.com");
    }
// close all the browsers
    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
