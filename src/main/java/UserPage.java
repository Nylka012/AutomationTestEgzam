import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class UserPage extends BasePage{

    @FindBy(xpath = "//ul[@class='nav navbar-nav navbar-right']//a")
    private WebElement logoutLink;

    @FindBy(css = "#sk1")
    private WebElement firstNumber;

    @FindBy(css = "#sk2")
    private WebElement secondNumber;

    @FindBy(css = "input[value='skaičiuoti']")
    private WebElement calculateButton;

    @FindBy(xpath = "//span[@id='sk2.errors']")
    private WebElement numberError;

    @FindBy(css = "a[href='/skaiciai']")
    private WebElement completedOperationsButton;

    @FindBy(xpath = "//table/tbody/tr")
    private List<WebElement> results;


    public UserPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getLogoutText() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(logoutLink));
        return logoutLink.getText();
    }
    public void clickLogout(){
        logoutLink.click();
    }
    public void enterFirstNumber(int number) {
        firstNumber.clear();
        firstNumber.sendKeys(String.valueOf(number));
    }

    public void enterSecondNumber(int number) {
        secondNumber.clear();
        secondNumber.sendKeys(String.valueOf(number));
    }
    public void enterCalculateButton(){
        calculateButton.click();
    }
    public String getNumberError() {
        return numberError.getText().trim();
    }

    public void clickCompletedOperationsButton(){
        completedOperationsButton.click();
    }
    public boolean isOperationPresent(String expected) {
        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        for (WebElement row : rows) {
            if (row.getText().contains(expected)) {
                return true;
            }
        }
        return false;
    }
}
