package TestRannerPage;

import AllPages.ProductSearch;
import MainPage.BasePage;
import Utility_resource.UtilityFile;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Utility_resource.SummaryListener.class)
public class ProductSortingTest extends BasePage {
    @Test(priority = 1,enabled = true)
    public void Sorting1() throws InterruptedException {
        test = extent.createTest("Product Sorting -Price High to Low",
                "Verify products are sorted correctly from highest price to lowest price ");
        try {
            ProductSearch pdh = new ProductSearch(driver, test);
            pdh.InputLogin("standard_user", "secret_sauce");
            //  Perform SortingPrice (high to low)
            test.info("Sorting products by Price high to low ");
            pdh.ProductSortingInput("Price (high to low)");
            String ss1 = UtilityFile.captureScreenshot(driver, "01_Sorted_high to low)");
            test.pass(" Products sorted successfully by name Price high to low").addScreenCaptureFromPath(ss1);

            boolean Item1visible =pdh.ProductitemDisplayed(pdh.ProductItem1);
            Assert.assertTrue(Item1visible, "Product item1 is not visible after sorting");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }

    }
    @Test(priority = 2,enabled = true)
    public void Sorting2() throws InterruptedException {
        test = extent.createTest("Product Sorting -Price Low to High",
                "Verify products are sorted correctly from lowest price to highest price ");
        try {
            ProductSearch pdh = new ProductSearch(driver, test);
            pdh.InputLogin("standard_user", "secret_sauce");
            //  Perform SortingPrice (high to low)
            test.info("Sorting products by Price low to high ");
            pdh.ProductSortingInput("Price (low to high)");
            String ss2 = UtilityFile.captureScreenshot(driver, "02_Sorted_low to high)");
            test.pass(" Products sorted successfully by name Price low to high").addScreenCaptureFromPath(ss2);

            boolean Item2visible =pdh.ProductitemDisplayed(pdh.ProductItem2);
            Assert.assertTrue(Item2visible, "Product item2 is not visible after sorting");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }
    @Test(priority = 3,enabled = true)
    public void Sorting3() throws InterruptedException {
        test = extent.createTest("Product Sorting - Z to A",
                "Verify products are sorted correctly from Char Z to A ");
        try {
            ProductSearch pdh = new ProductSearch(driver, test);
            pdh.InputLogin("standard_user", "secret_sauce");
            //  Perform SortingPrice (high to low)
            test.info("Sorting products by  Z to A ");
            pdh.ProductSortingInput("Name (Z to A)");
            String ss3 = UtilityFile.captureScreenshot(driver, "03_Sorted_Z to A)");
            test.pass(" Products sorted successfully by name Z to A").addScreenCaptureFromPath(ss3);

            boolean Item3visible =pdh.ProductitemDisplayed(pdh.ProductItem3);
            Assert.assertTrue(Item3visible, "Product item3 is not visible after sorting");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }
    @Test(priority = 4,enabled = true)
    public void Sorting4() throws InterruptedException {
        test = extent.createTest("Default Sorting - A to Z",
                "Verify Default Sorting  Char A to Z ");
        try {
            ProductSearch pdh = new ProductSearch(driver, test);
            pdh.InputLogin("standard_user", "secret_sauce");
            // Refresh page
            driver.navigate().refresh();
            test.info("page refresh");
            //  Perform SortingPrice (high to low)
            test.info("Default Sorting  Char A to Z ");
            pdh.ProductSortingInput("Name (A to Z)");
            String ss4 = UtilityFile.captureScreenshot(driver, "04_Sorted_Z to Z)");
            test.pass("Default Sorting  Char A to Z successfully ").addScreenCaptureFromPath(ss4);

            boolean Item3visible =pdh.ProductitemDisplayed(pdh.ProductItem3);
            Assert.assertTrue(Item3visible, "Product item3 is not visible after sorting");

        } catch (InterruptedException e) {
            test.fail(" TEST FAILED — Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            test.fail(" TEST FAILED — Error: " + e.getMessage());
            throw e;

        }
    }
        }
