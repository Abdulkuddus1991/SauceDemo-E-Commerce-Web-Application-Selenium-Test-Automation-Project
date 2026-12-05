package AllPages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Logout {
    public WebDriver driver;
    public ExtentTest test;


    @FindBy(id = "user-name")
    public WebElement InputUsername;

    @FindBy(id = "password")
    public WebElement InputPassword;

    @FindBy(id = "login-button")
    public WebElement ClickSubmit;

    @FindBy(css = ".title")
    public WebElement PageTitle;  // Shows "Products" after login

    @FindBy(css = ".login_logo")
    public WebElement LoginLogo;    // Shows on login page — use for logout check

    @FindBy(css = "#react-burger-menu-btn")
    public WebElement HamburgerMenu;

    @FindBy(css = "#logout_sidebar_link")
    public WebElement clickLogout;

    public Login_Logout(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;
        PageFactory.initElements(driver, this);
    }

    //  Check: After login, "Products" title is visible
    public boolean isPageTitleDisplayed() {
        try {
            return PageTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    //  Check: After logout, App Logo is visible (back at login page)
    public boolean isLoginLogoDisplayed() {
        try {
            return LoginLogo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public boolean InputLogin_out(String Username, String password) throws InterruptedException {
        // === Enter Username ===
        if (test != null) test.info("Entering username: " + Username);
        InputUsername.sendKeys(Username);
        Thread.sleep(2000);

        // === Enter Password ===
        if (test != null) test.info("Entering password...");
        InputPassword.sendKeys(password);
        Thread.sleep(2000);

        // === Click Login Button ===
        if (test != null) test.info("Clicking login button...");
        ClickSubmit.click();
        Thread.sleep(3000);

        //  Check: Login Success = Page Title Visible
        if (test != null) {
            if (isPageTitleDisplayed()) {
                test.pass("Login successful — Page Title is visible");
            } else {
                test.fail("Login failed — Page Title NOT found");
            }
        }

        // === Open Hamburger Menu ===
        Thread.sleep(2000);
        if (test != null) test.info("Opening hamburger menu...");
        HamburgerMenu.click();
        Thread.sleep(2000);

        // === Click Logout ===
        if (test != null) test.info("Clicking logout...");
        clickLogout.click();
        Thread.sleep(3000);

        if (test != null) test.pass("Logout completed successfully");

        //  After logout: check back at login page
        return isLoginLogoDisplayed();
    }


}






