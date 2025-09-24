package tests;

import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {
    @Test
    public void testSignUp() {
        driver.get(baseUrl + "/signup");
        // TODO: fill sign-up form and assert success
    }
}
