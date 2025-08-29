import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class NegativeRecordSearchTest extends BaseTest{

    @Test

    void negativeRecordSearch(){
        HomePage homepage = new HomePage(driver);
        UserPage userpage = new UserPage(driver);
        homepage.enterLoginUsername();
        homepage.enterLoginPassword();
        homepage.clickLoginButton();
        userpage.clickCompletedOperationsButton();
        assertFalse(userpage.isOperationPresent("100 + 28 128"));
    }
}
