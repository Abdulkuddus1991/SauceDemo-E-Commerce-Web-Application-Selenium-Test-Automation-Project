package AllPages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class ProductSearch extends LoginPage {
    @FindBy(css = "select[aria-label='Sort products']")
    public WebElement sortProductsDropdown;

    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Fleece Jacket']")
    public WebElement ProductItem1;

    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Onesie']")
    public WebElement ProductItem2;

    @FindBy(xpath = "//div[normalize-space()='Test.allTheThings() T-Shirt (Red)']")
    public WebElement ProductItem3;

    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Backpack']")
    public WebElement  ProductItem4;
  //  @FindBy(className = "inventory_item_name")
   // public WebElement firstProduct;  //  Make sure this locator exists too!

    //  Main Constructor
    public ProductSearch(WebDriver driver, ExtentTest test) {
        super(driver, test);
        PageFactory.initElements(driver, this);
    }

    //  Helper Constructor
    public ProductSearch(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean ProductitemDisplayed(WebElement ProductItem) {
        try {
            return ProductItem.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    //  Fixed Method
    public void ProductSortingInput(String productKeyName) throws InterruptedException {
        Select sortSelect = new Select(sortProductsDropdown);

        //  Use the PARAMETER in your log message — dynamic & clear
        if (test != null) test.info("Sorting products by: " + productKeyName);

        //  Pass the PARAMETER — NOT hardcoded text or variable name!
        sortSelect.selectByVisibleText(productKeyName);
        Thread.sleep(2000);

        // Click the FIRST PRODUCT — NOT the dropdown!
      //  if (test != null) test.info("Selecting first product...");
       // firstProduct.click();
       // if (test != null) test.pass("Product selected successfully");
    }

    }
