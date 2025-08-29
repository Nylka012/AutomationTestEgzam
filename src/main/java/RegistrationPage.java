import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{

    @FindBy(css = "#username")
    private WebElement usernameInput;

    @FindBy(css = "#password")
    private WebElement passwordInput;

    @FindBy(css = "#passwordConfirm")
    private WebElement passwordConfirmInput;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    @FindBy(id = "passwordConfirm.errors")
    private WebElement passwordConfirmError;

    @FindBy(xpath = "//span[contains(text(),'Sėkmingai atsijungėte')]")
    private WebElement logoutSuccessMessage;

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username){
        usernameInput.sendKeys(username);
    }
    public void enterPassword(){
        passwordInput.sendKeys("Cucumber14!");
    }
    public void enterPasswordConfirm(){
        passwordConfirmInput.sendKeys("Cucumber14!");
    }
    public void clickSubmitButton(){
        submitButton.click();
    }
    public String getPasswordConfirmError() {
        return passwordConfirmError.getText().trim();
    }
    public String getLogoutMessage() {
        return logoutSuccessMessage.getText().trim();
    }
}
