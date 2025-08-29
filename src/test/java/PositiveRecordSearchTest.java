import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PositiveRecordSearchTest extends BaseTest{

    @Test

    void positiveRecordSearch(){
        HomePage homepage = new HomePage(driver);
        UserPage userpage = new UserPage(driver);
        homepage.enterLoginUsername();
        homepage.enterLoginPassword();
        homepage.clickLoginButton();
        userpage.clickCompletedOperationsButton();
        assertTrue(userpage.isOperationPresent("50 + 25 75"));

    }
}
