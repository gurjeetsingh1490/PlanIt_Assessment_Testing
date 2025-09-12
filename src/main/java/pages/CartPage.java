
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//Xpaths for test case :1
public class CartPage extends BasePage {
	private By StuffedFrog=By.xpath("(//a[contains(text(),'Buy')])[2]");
	private By FluffyBunny=By.xpath("(//a[contains(text(),'Buy')])[4]");
	private By ValentineBeer=By.xpath("(//a[contains(text(),'Buy')])[7]");
	private By ClickShp=By.xpath("//a[contains(text(),'Shop')]");
	private By CrtClk=By.xpath("//a[contains(text(),'Cart (')]");
	
    public CartPage(WebDriver driver) {
        super(driver);
    }
    //Click on Shop button
    public void ClkShop() {
    	driver.findElement(ClickShp).click();
    }
    // Add 2 quantity for frog item
    public void StufFrg() {

    for (int i=0;i<2;i++)	{
    	 
    	   driver.findElement(StuffedFrog).click();
    }
    }
    // Add 5 quantity for Fluffy Bunny item
    public void FluffyBun() {
    for (int i=0;i<5;i++)	{
   	 
 	   driver.findElement(FluffyBunny).click();
 }
 }  
    //Add 3 quantity for Valantine beer item
public void ValantineBeer() {
for (int i=0;i<3;i++)	{
	 
	   driver.findElement(ValentineBeer).click();
}
}  
//Click on "Cart" button/menu
public void CartClik() {
	driver.findElement(CrtClk).click();
}
    

    public double getSubTotal(String productName) {
        String Xp1 = "//td[contains(text(),'" + productName + "')]/following-sibling::td[3]";
        String text = driver.findElement(By.xpath(Xp1)).getText().replace("$", "");
        return Double.parseDouble(text);
    }
// Verify the sub total calculation
    public double getTotal() {
        String totalText = driver.findElement(By.xpath("//strong[@class='total ng-binding']")).getText().replace("Total: ", "");
        return Double.parseDouble(totalText);
    }
    
    
}
