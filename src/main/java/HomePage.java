import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

@FindBy(css = "a[href='/registruoti']")
private WebElement createNewButton;

@FindBy(css = "input[placeholder='Prisijungimo vardas']")
private WebElement loginUsername;

@FindBy(css = "input[placeholder='Slaptažodis']")
private WebElement loginPassword;

@FindBy(css = "button[type='submit']")
private WebElement loginButton;

@FindBy(xpath = "//span[contains(text(),'slaptažodis yra neteisingi')]")
private WebElement loginErrorMessage;

    public HomePage(WebDriver driver) {

        super(driver);
    }
public void clickOnCreateNew(){
        createNewButton.click();
}
public void enterLoginUsername(){
        loginUsername.sendKeys("John");
}
public void enterLoginPassword(){
        loginPassword.sendKeys("Cucumber321");
}
public void clickLoginButton(){
        loginButton.click();
}
    public String getLoginErrorMessage() {
        return loginErrorMessage.getText().trim();
    }
}
