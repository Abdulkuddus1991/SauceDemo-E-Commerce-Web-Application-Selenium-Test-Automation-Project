package TestRannerPage;

import AllPages.CheckOut;
import MainPage.BasePage;
import Utility_resource.UtilityFile;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Utility_resource.SummaryListener.class)
public class OrderCompleteTest extends BasePage {
    @Test(priority = 1, enabled = true)
    public void OrderCompletion() throws InterruptedException {
        test = extent.createTest("order completion", "verify that complete order process with valid data");
        try {
            CheckOut CHko = new CheckOut(driver, test);
            CHko.InputLogin("standard_user", "secret_sauce");
            CHko.CompleteOrder();

            Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/checkout-complete.html"));

            String ss1 = UtilityFile.captureScreenshot(driver, "01_order completion");
            test.pass("verify that complete order process with valid data").addScreenCaptureFromPath(ss1);
        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }

    }



    @Test(priority = 2, enabled = true)
    public void OrderCheckout1() throws InterruptedException {
        test = extent.createTest("order checkout without first name", "verify that order checkout without first name");
        try {
            CheckOut CHko = new CheckOut(driver, test);
            CHko.InputLogin("standard_user", "secret_sauce");
            CHko.Backpack.click();
            Thread.sleep(2000);
            CHko.AddProduct.click();
            Thread.sleep(2000);
            CHko.Cart.click();
            Thread.sleep(2000);
            CHko.Checkout.click();
            Thread.sleep(2000);
            CHko.FirstName.sendKeys("");
            Thread.sleep(2000);
            CHko.Lastname.sendKeys("kuddus");
            Thread.sleep(2000);
            CHko.PostalCode.sendKeys("123");
            Thread.sleep(2000);
            CHko.Continue.click();
            Thread.sleep(2000);

            String expectedError="Error: First Name is required";
            String actualError = CHko.getErrorMessage();
            Assert.assertEquals(expectedError, actualError, "Error mismatch");

            String ss2 = UtilityFile.captureScreenshot(driver, "02_order checkout without first name");
            test.pass("verify that order checkout without first name").addScreenCaptureFromPath(ss2);
        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }
    @Test(priority = 3, enabled = true)
    public void OrderCheckout2() throws InterruptedException {
        test = extent.createTest("order checkout without last name", "verify that order checkout without last name");
        try {
            CheckOut CHko = new CheckOut(driver, test);
            CHko.InputLogin("standard_user", "secret_sauce");
            CHko.Backpack.click();
            Thread.sleep(2000);
            CHko.AddProduct.click();
            Thread.sleep(2000);
            CHko.Cart.click();
            Thread.sleep(2000);
            CHko.Checkout.click();
            Thread.sleep(2000);
            CHko.FirstName.sendKeys("Abdul");
            Thread.sleep(2000);
            CHko.Lastname.sendKeys("");
            Thread.sleep(2000);
            CHko.PostalCode.sendKeys("123");
            Thread.sleep(2000);
            CHko.Continue.click();
            Thread.sleep(2000);

            String expectedError="Error: Last Name is required";
            String actualError = CHko.getErrorMessage();
            Assert.assertEquals(expectedError, actualError, "Error mismatch");

            String ss3 = UtilityFile.captureScreenshot(driver, "03_order checkout without last name");
            test.pass("verify that order checkout without first name").addScreenCaptureFromPath(ss3);
        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }
    @Test(priority = 4, enabled = true)
    public void OrderCheckout3() throws InterruptedException {
        test = extent.createTest("order checkout without postal code", "verify that order checkout without postal code");
        try {
            CheckOut CHko = new CheckOut(driver, test);
            CHko.InputLogin("standard_user", "secret_sauce");
            CHko.Backpack.click();
            Thread.sleep(2000);
            CHko.AddProduct.click();
            Thread.sleep(2000);
            CHko.Cart.click();
            Thread.sleep(2000);
            CHko.Checkout.click();
            Thread.sleep(2000);
            CHko.FirstName.sendKeys("Abdul");
            Thread.sleep(2000);
            CHko.Lastname.sendKeys("kuddus");
            Thread.sleep(2000);
            CHko.PostalCode.sendKeys("");
            Thread.sleep(2000);
            CHko.Continue.click();
            Thread.sleep(2000);

            String expectedError="Error: Postal Code is required";
            String actualError = CHko.getErrorMessage();
            Assert.assertEquals(expectedError, actualError, "Error mismatch");

            String ss4 = UtilityFile.captureScreenshot(driver, "04_order checkout without postal code");
            test.pass("verify that order checkout without postal code").addScreenCaptureFromPath(ss4);
        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }
    @Test(priority = 5, enabled = true)
    public void OrderCompletion1() throws InterruptedException {
        test = extent.createTest("order completion back to product page", "verify that complete order process with valid data and back to product page");
        try {
            CheckOut CHko = new CheckOut(driver, test);
            CHko.InputLogin("standard_user", "secret_sauce");
            CHko.CompleteOrder();
            Thread.sleep(2000);
            CHko.BackToPage.click();
            Thread.sleep(2000);
            Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory.html"));

            String ss5 = UtilityFile.captureScreenshot(driver, "05_order completion back to product page");
            test.pass("verify that complete order process with valid data and back to product page").addScreenCaptureFromPath(ss5);
        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }

    }

}