package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {
    @Test
    public void testAddOneItemAndCheckout() {
        driver.get(baseUrl + "/products");
        // TODO: Add 1 item, go to cart, checkout
        Assert.assertTrue(true);
    }

    @Test
    public void testAddTwoItemsAndCheckout() {
        driver.get(baseUrl + "/products");
        // TODO: Add 2 items, go to cart, checkout
        Assert.assertTrue(true);
    }
}
