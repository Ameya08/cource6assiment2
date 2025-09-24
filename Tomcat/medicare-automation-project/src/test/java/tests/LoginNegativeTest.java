package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginNegativeTest extends BaseTest {
    @Test
    public void testInvalidLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.open(baseUrl);
        lp.login("invalid", "wrong");
        Assert.assertTrue(driver.getPageSource().contains("Invalid credentials"));
    }
}
