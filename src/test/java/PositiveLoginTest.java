import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositiveLoginTest extends BaseTest{

    @Test
    void positiveLogin(){
        HomePage homepage = new HomePage(driver);
        UserPage userpage = new UserPage(driver);
        homepage.enterLoginUsername();
        homepage.enterLoginPassword();
        homepage.clickLoginButton();
        assertEquals("Logout, " + "John", userpage.getLogoutText());
    }
}
