package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void testValidLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.open(baseUrl);
        lp.login("validUser", "validPass");
        Assert.assertTrue(driver.getTitle().contains("Home")); // placeholder assertion
    }
}
