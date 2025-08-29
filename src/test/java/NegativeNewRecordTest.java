import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NegativeNewRecordTest extends BaseTest{

    @Test
    void negativeRecord(){
        HomePage homepage = new HomePage(driver);
        UserPage userpage = new UserPage(driver);
        homepage.enterLoginUsername();
        homepage.enterLoginPassword();
        homepage.clickLoginButton();
        userpage.enterFirstNumber(20);
        userpage.enterSecondNumber(-2);
        userpage.enterCalculateButton();
        assertEquals("Validacijos klaida: skaičius negali būti neigiamas", userpage.getNumberError());
    }
}
