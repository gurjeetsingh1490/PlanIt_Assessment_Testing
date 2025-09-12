
package pages;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private By contactLink = By.xpath("//a[normalize-space()='Contact']");

    public HomePage(WebDriver driver) {
        super(driver);
    }
// method to click on contact menu
    public void goToContactPage(){
    	System.out.println("Clicked Contact menu, now on Contact page");
    	
        driver.findElement(contactLink).click();
    }
}
