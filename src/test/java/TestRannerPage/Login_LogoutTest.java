package TestRannerPage;

import AllPages.Login_Logout;
import MainPage.BasePage;
import Utility_resource.UtilityFile;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.Instant;

public class Login_LogoutTest extends BasePage {
    @Test(priority = 1,enabled = true)

        public void verifyPageTitleAfterLogin() throws InterruptedException {
            test = extent.createTest("Page Title Verification",
                    "Verify 'Products' page title is displayed after successful login");

            Login_Logout LLpage = new Login_Logout(driver, test);
            // Enter credentials & login
            LLpage.InputUsername.sendKeys("standard_user");
            LLpage.InputPassword.sendKeys("secret_sauce");
            LLpage.ClickSubmit.click();
            Thread.sleep(3000);

//  PAGE TITLE ASSERTION
        boolean titleIsVisible =LLpage.isPageTitleDisplayed();
        Assert.assertTrue(titleIsVisible, "Page is visible after login");

        String ss1= UtilityFile.captureScreenshot(driver, "PageTitle_Visible");
        test.pass("Page title is visible after login").addScreenCaptureFromPath(ss1);
       Thread.sleep(5000);
    }
    //  Test 2: Page Logo Assertion (after logout)
    @Test(priority = 2,enabled = true)
    
    public void verifyPageLogoAfterLogout() throws InterruptedException {
        test = extent.createTest(" login Page Logo Verification",
                "Verify login page is displayed after logout");

        Login_Logout LLpage = new Login_Logout(driver, test);

        // First: login
        LLpage.InputUsername.sendKeys("standard_user");
        LLpage.InputPassword.sendKeys("secret_sauce");
        LLpage.ClickSubmit.click();
        Thread.sleep(3000);

        // Then: logout
        LLpage.HamburgerMenu.click();
        Thread.sleep(2000);
        LLpage.clickLogout.click();
        Thread.sleep(3000);

        //  PAGE LOGO ASSERTION
        boolean logoIsVisible = LLpage.isLoginLogoDisplayed();
        Assert.assertTrue(
                logoIsVisible,
                " App Logo is  displayed after logout");

        test.pass("login page Logo is displayed — returned to login page");
        String ssLogo = UtilityFile.captureScreenshot(driver, " login PageLogo_Verified");
        test.addScreenCaptureFromPath(ssLogo);
        Thread.sleep(5000);
    }

    }
