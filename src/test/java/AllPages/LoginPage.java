package AllPages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;




public class LoginPage {

    public WebDriver driver;
    public ExtentTest test;

    // Locators
    @FindBy(id = "user-name")
    public WebElement usernameField;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(id = "login-button")
    public WebElement loginButton;

    @FindBy(css="h3[role='alert']")
    public WebElement ErrorMessageElement;

    // MAIN Constructor — THIS one initializes EVERYTHING
    public LoginPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        PageFactory.initElements(driver, this);
    }
    public LoginPage(WebDriver driver) {
        this(driver, null);}

    public void InputLogin(String username, String password) throws InterruptedException {
        if (test != null) test.info("Entering username...");
        usernameField.sendKeys(username);
        Thread.sleep(2000);
        if (test != null) test.info("Entering password...");
        passwordField.sendKeys(password);
        Thread.sleep(2000);
        if (test != null) test.info("Clicking login...");
        loginButton.click();
        Thread.sleep(2000);
    }


    public String getErrorMessage() {
        return ErrorMessageElement.getText().trim();
    }
}


