
package tests;

import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactPage;
import pages.HomePage;

public class ContactTest extends BaseTest {

    @Test
    public void testContactPageErrors() {
        HomePage home = new HomePage(driver);
        home.goToContactPage();

        ContactPage contact = new ContactPage(driver);
        contact.clickSubmit();
        Assert.assertTrue(contact.hasErrorMessages(), "Error messages should appear");

        contact.populateMandatoryFields("Gurjeet Singh", "gurjeetsingh14@gmail.com", "Hello PlanIt Team !!!");
        Assert.assertTrue(contact.isErrorGone(), "Error messages should be gone after populating fields");
    }

   @Test(invocationCount = 5)
   public void testSuccessfulSubmission() {
       HomePage home = new HomePage(driver);
       home.goToContactPage();
// values used to enter in the mandatory fields
      ContactPage contact = new ContactPage(driver);
       contact.populateMandatoryFields("GURJEET THIND", "gurjeetthind89@gmail.com", "Hi PlanIt !!!!!");
       contact.clickSubmit();
       //validate error message
       driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
       Assert.assertTrue(contact.SuccessMessage(), "Success Message Not Dislayed");

   }
}
