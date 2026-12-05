package AllPages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOut  extends LoginPage{

    @FindBy(css = "a[id='item_4_title_link'] div[class='inventory_item_name ']")
    public WebElement Backpack;
    @FindBy(css = "#add-to-cart")
    public WebElement AddProduct;
    @FindBy(css=".shopping_cart_badge")
    public WebElement Cart;
    @FindBy(css = "#checkout")
    public WebElement Checkout;
    @FindBy(css = "#first-name")
    public WebElement FirstName;
    @FindBy(css = "#last-name")
    public WebElement Lastname;
    @FindBy(css = "#postal-code")
    public WebElement PostalCode;
    @FindBy(css = "#continue")
    public WebElement Continue;
    @FindBy(css = "#finish")
    public WebElement Finish;
    @FindBy(css = "#back-to-products")
    public WebElement BackToPage;
    @FindBy(css="h3[role='alert']")
    public WebElement ErrorMessageElement;


    public  CheckOut(WebDriver driver , ExtentTest test){
        super(driver, test);
        PageFactory.initElements(driver,this);
    }
    public CheckOut(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    public void CompleteOrder() throws InterruptedException {
        if (test != null) test.info("select item");
        Backpack.click();
        Thread.sleep(2000);
        if (test != null) test.info(" Product add to cart ");
        AddProduct.click();
        Thread.sleep(200);
        if (test != null) test.info("Open cart page");
        Cart.click();
        Thread.sleep(2000);
        if (test != null) test.info("click checkout button");
        Checkout.click();
        Thread.sleep(2000);
        if(test!=null) test.info("Fill the first name");
        FirstName.sendKeys("muhib");
        Thread.sleep(200);
        if (test!= null) test.info("Fill the last name");
        Lastname.sendKeys("khan");
        Thread.sleep(2000);
        if(test!=null) test.info("Fill postal code");
        PostalCode.sendKeys("123");
        if(test!=null) test.info("Click continue");
        Continue.click();
        Thread.sleep(2000);
        if(test!=null) test.info("Click finish");
        Finish.click();
        Thread.sleep(2000);
    }
    public String getErrorMessage() {
        return ErrorMessageElement.getText().trim();
    }
}
