package TestRannerPage;

import AllPages.AddToCart;
import MainPage.BasePage;
import Utility_resource.UtilityFile;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest1 extends BasePage {
    @Test(priority = 1, enabled = true)
    public void AddProduct1() throws InterruptedException {
        test = extent.createTest("Add Single product item  to Cart",
                "Verify Add single item and verify cart badge updates ");
        try {
            AddToCart AAct = new AddToCart(driver, test);
            AAct.InputLogin("standard_user", "secret_sauce");
            test.info(" Add single item to Cart");
            AAct.AddItemInput();
            String ss1 = UtilityFile.captureScreenshot(driver, "01_Add Product)");
            test.pass(" Add single item to cart Successfully").addScreenCaptureFromPath(ss1);
            String actualCount = AAct.GetCartCount(AAct.CartBadge);
            Assert.assertEquals(actualCount, "1", " Cart count is wrong");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }


    }

    @Test(priority = 2, enabled = true)
    public void AddProduct2() throws InterruptedException {
        test = extent.createTest("Add multiple product items  to Cart",
                "Verify Add Three items and verify cart badge updates ");
        try {
            AddToCart AAct = new AddToCart(driver, test);
            AAct.InputLogin("standard_user", "secret_sauce");
            test.info(" Three items add to Cart");
            AAct.AddItem3();
            String ss2 = UtilityFile.captureScreenshot(driver, "02_Add Product)");
            test.pass(" Three item add to cart Successfully").addScreenCaptureFromPath(ss2);
            String actualCount = AAct.GetCartCount(AAct.CartBadge3);
            Assert.assertEquals(actualCount, "3", " Cart count is wrong");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }

    @Test(priority = 3, enabled = true)
    public void AddProduct3() throws InterruptedException {
        test = extent.createTest(" Remove product from Cart",
                "Verify Remove items and verify cart badge updates ");
        try {
            AddToCart AAct = new AddToCart(driver, test);
            AAct.InputLogin("standard_user", "secret_sauce");
            test.info(" Remove items from  Cart");
            AAct.RemoveItem1();
            String ss2 = UtilityFile.captureScreenshot(driver, "03_Remove Product)");
            test.pass(" Remove item  cart from Successfully").addScreenCaptureFromPath(ss2);
            String actualCount = AAct.GetCartCount(AAct.CartBadge4);
            Assert.assertEquals(actualCount, "2", " Cart count is wrong");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;
        }
    }
    @Test(priority = 4, enabled = true)
    public void AddProduct4() throws InterruptedException {
        test = extent.createTest(" Add,Remove and continue Shopping",
                "Verify Add ,Remove items and continue shopping ");
        try {
            AddToCart AAct = new AddToCart(driver, test);
            AAct.InputLogin("standard_user", "secret_sauce");
            test.info("Add,Remove and continue Shopping");
            AAct.ContinueShopping();
            Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory.html"));
            String ss4 = UtilityFile.captureScreenshot(driver, "04_Remove Product)");
            test.pass(" Verify Add ,Remove items and continue shopping").addScreenCaptureFromPath(ss4);

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;
        }
    }
}