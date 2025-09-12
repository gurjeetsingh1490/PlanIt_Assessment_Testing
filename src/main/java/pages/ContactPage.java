
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage extends BasePage {
    private By submitButton = By.xpath("//a[contains(text(),'Submit')]");
    private By forenameField = By.xpath("//input[@name='forename']");
    private By emailField = By.xpath("//input[@name='email']");
    private By messageField = By.xpath("//textarea[@id='message']");
    private By errorMessages = By.xpath("//div[@class='alert alert-error ng-scope']");
    private By SuccessMsg=By.xpath("//div[@class='alert alert-success']");

    public ContactPage(WebDriver driver) {
        super(driver);
    }
// Click on Submit button
    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }
// Verify the mandatory error messages
    public boolean hasErrorMessages() {
        return !driver.findElements(errorMessages).isEmpty();
    }
// Enter values for the mandatory fields
    public void populateMandatoryFields(String forename, String email, String message) {
        driver.findElement(forenameField).sendKeys(forename);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(messageField).sendKeys(message);
    }

    public boolean isErrorGone() {
        return driver.findElements(errorMessages).isEmpty();
        
    }
    // Verify the error messages are gone
    public boolean SuccessMessage() {
    	return driver.findElement(SuccessMsg).isDisplayed();
    	
    }
}

