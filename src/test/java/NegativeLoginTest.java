import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NegativeLoginTest extends BaseTest{

    @Test

    void negativeLogin(){
        HomePage homepage = new HomePage(driver);

        homepage.enterLoginUsername();
        homepage.clickLoginButton();
        assertEquals("Įvestas prisijungimo vardas ir/ arba slaptažodis yra neteisingi", homepage.getLoginErrorMessage());
    }
}
