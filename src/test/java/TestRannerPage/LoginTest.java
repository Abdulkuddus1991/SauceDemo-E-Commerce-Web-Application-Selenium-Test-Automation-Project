package TestRannerPage;

import AllPages.LoginPage;
import MainPage.BasePage;
import Utility_resource.UtilityFile;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Utility_resource.SummaryListener.class)
public class LoginTest extends BasePage {
    String expectedInventoryUrl = "https://www.saucedemo.com/inventory.html";
    String expectedLoginError = "Epic sadface: Username and password do not match any user in this service";
    String expectedLockedError = "Epic sadface: Sorry, this user has been locked out.";
    String expectedBlankUserError = "Epic sadface: Username is required";
    String expectedBlankPassError = "Epic sadface: Password is required";
    @Test(priority = 1,enabled = true)
    public void LoginValidCredential() throws InterruptedException {
        test = extent.createTest("Login with Valid Credentials", "Verify successful login");
        try {
            test.info("Test started");
            LoginPage loginPage = new LoginPage(driver, test);
            String ss1 = UtilityFile.captureScreenshot(driver, "01_LoginPage");
            test.info("Login page opened").addScreenCaptureFromPath(ss1);
            loginPage.InputLogin("standard_user", "secret_sauce");

            Assert.assertEquals(driver.getCurrentUrl(), expectedInventoryUrl, "URL mismatch");

            String ss2 = UtilityFile.captureScreenshot(driver, "02_HomePage");
            test.info("Login successful").addScreenCaptureFromPath(ss2);
        }
        catch (Exception e) {
            String ssFail = UtilityFile.captureScreenshot(driver, "Fail_ValidLogin");
            test.fail("Test failed " + e.getMessage()).addScreenCaptureFromPath(ssFail);
            throw e;
        }
    }
    @Test(priority = 2, enabled = true)
    public void InvalidCredential() throws InterruptedException {
        test = extent.createTest("Login with Invalid Credentials", "Verify error for wrong login");
        try {
            LoginPage loginPage = new LoginPage(driver, test);
            loginPage.InputLogin("wronguser", "secret_sauce");
            String ss3 = UtilityFile.captureScreenshot(driver, "03_InvalidLoginError");
            test.info("Error displayed").addScreenCaptureFromPath(ss3);

            String actualError = loginPage.getErrorMessage();
            Assert.assertEquals(expectedLoginError, actualError, "Error mismatch");


        }
        catch (Exception e) {
            String ssFail = UtilityFile.captureScreenshot(driver, "Fail_InvalidLogin");
            test.fail("Test failed " + e.getMessage()).addScreenCaptureFromPath(ssFail);
            throw e;
        }
    }

    @Test(priority = 3,enabled = true)
    public void LockedOutUserLogin() throws InterruptedException {
        test = extent.createTest("Login with Locked User", "Verify locked user cannot login");
        try {
            LoginPage loginPage = new LoginPage(driver, test);
            loginPage.InputLogin("locked_out_user", "secret_sauce");
            String ss4 = UtilityFile.captureScreenshot(driver, "04_LockedUserError");
            test.info("Locked error shown").addScreenCaptureFromPath(ss4);

            Assert.assertEquals(loginPage.getErrorMessage(), expectedLockedError, "Locked error mismatch");

        }
        catch (Exception e) {
            String ssFail = UtilityFile.captureScreenshot(driver, "Fail_LockedUser");
            test.fail("Test failed " + e.getMessage()).addScreenCaptureFromPath(ssFail);
            throw e;
        }
    }
    @Test(priority = 4,enabled = true)
    public void BlankUsername() throws InterruptedException {
        test = extent.createTest("Blank Username Field", "Verify error when username empty");
        try {
            LoginPage loginPage = new LoginPage(driver, test);
            loginPage.InputLogin("", "secret_sauce");
            String ss5 = UtilityFile.captureScreenshot(driver, "05_BlankUserError");
            test.info("Blank username error shown").addScreenCaptureFromPath(ss5);

            Assert.assertEquals(loginPage.getErrorMessage(), expectedBlankUserError, "Blank user error mismatch");
        }
        catch (Exception e) {
            String ssFail = UtilityFile.captureScreenshot(driver, "Fail_BlankUser");
            test.fail("Test failed " + e.getMessage()).addScreenCaptureFromPath(ssFail);
            throw e;
        }
    }
    @Test(priority = 5,enabled = true)
    public void BlankPassword() throws InterruptedException {
        test = extent.createTest("Blank Password Field", "Verify error when password empty");
        try {
            LoginPage loginPage = new LoginPage(driver, test);
            loginPage.InputLogin("standard_user", "");
            String ss6 = UtilityFile.captureScreenshot(driver, "6_BlankPassError");
            test.info("Blank password error shown").addScreenCaptureFromPath(ss6);

            Assert.assertEquals(loginPage.getErrorMessage(), expectedBlankPassError, "Blank password error mismatch");

        }
        catch (Exception e) {
            String ssFail = UtilityFile.captureScreenshot(driver, "Fail_BlankPass");
            test.fail("Test failed " + e.getMessage()).addScreenCaptureFromPath(ssFail);
            throw e;
        }
    }
    }
