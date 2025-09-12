
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;

public class CartTest extends BaseTest {

    @Test
    public void testCartCalculations() {
        HomePage home = new HomePage(driver);
        // Buy products: 2 Frogs, 5 Bunnies, 3 Bears as per test case 3

        CartPage cart = new CartPage(driver);
        cart.ClkShop();
        cart.StufFrg();
        cart.FluffyBun();
        cart.ValantineBeer();
        cart.CartClik();
        
// calculation formaula to verify the amount and quantity
        double frogSubtotal = cart.getSubTotal("Stuffed Frog");
        double bunnySubtotal = cart.getSubTotal("Fluffy Bunny");
        double bearSubtotal = cart.getSubTotal("Valentine Bear");

        Assert.assertEquals(frogSubtotal, 2 * 10.99); 
        Assert.assertEquals(bunnySubtotal, 5 * 9.99);
        Assert.assertEquals(bearSubtotal, 3 * 14.99);

        double total = cart.getTotal();
        Assert.assertEquals(total, frogSubtotal + bunnySubtotal + bearSubtotal);
    }
}
