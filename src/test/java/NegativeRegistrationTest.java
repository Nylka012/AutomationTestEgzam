import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NegativeRegistrationTest extends BaseTest{

    @Test
    void negativeRegistration(){

        String username = "Nicole" + System.currentTimeMillis();
        HomePage homepage = new HomePage(driver);
        RegistrationPage registrationpage = new RegistrationPage(driver);
        homepage.clickOnCreateNew();
        registrationpage.enterUsername(username);
        registrationpage.enterPassword();
        registrationpage.clickSubmitButton();
        assertEquals("Įvesti slaptažodžiai nesutampa", registrationpage.getPasswordConfirmError());

    }
}
