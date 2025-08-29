import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PositiveRegistrationTest extends BaseTest{

    @Test
    void positiveRegistration(){

        String username = "Nicole" + System.currentTimeMillis();

        HomePage homepage = new HomePage(driver);
        RegistrationPage registrationpage = new RegistrationPage(driver);
        UserPage userpage = new UserPage(driver);
        homepage.clickOnCreateNew();
        registrationpage.enterUsername(username);
        registrationpage.enterPassword();
        registrationpage.enterPasswordConfirm();
        registrationpage.clickSubmitButton();
        assertEquals("Logout, " + username, userpage.getLogoutText());


    }
}
