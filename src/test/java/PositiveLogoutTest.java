import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositiveLogoutTest extends BaseTest {

    @Test
    void positiveLogout() {

        String username = "Nicole" + System.currentTimeMillis();

        HomePage homepage = new HomePage(driver);
        RegistrationPage registrationpage = new RegistrationPage(driver);
        UserPage userpage = new UserPage(driver);
        homepage.clickOnCreateNew();
        registrationpage.enterUsername(username);
        registrationpage.enterPassword();
        registrationpage.enterPasswordConfirm();
        registrationpage.clickSubmitButton();
        userpage.clickLogout();
        assertEquals("Sėkmingai atsijungėte", registrationpage.getLogoutMessage());

    }
}