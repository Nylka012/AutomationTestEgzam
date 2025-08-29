import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PositiveNewRecordTest extends BaseTest{

    @Test
    void positiveRecord(){
        HomePage homepage = new HomePage(driver);
        UserPage userpage = new UserPage(driver);
        ResultPage resultpage = new ResultPage(driver);
        homepage.enterLoginUsername();
        homepage.enterLoginPassword();
        homepage.clickLoginButton();
        userpage.enterFirstNumber(50);
        userpage.enterSecondNumber(25);
        userpage.enterCalculateButton();
        assertTrue(resultpage.isResultDisplayed());
        assertEquals("50 + 25 = 75", resultpage.getResultText());

    }
}
