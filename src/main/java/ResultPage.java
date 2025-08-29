import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ResultPage extends BasePage{

    @FindBy(css = "body h4")
    private WebElement result;

    public ResultPage(WebDriver driver) {
        super(driver);
    }
    public boolean isResultDisplayed() {
        return result.isDisplayed();
    }

    public String getResultText() {
        return result.getText().trim();
    }
}
