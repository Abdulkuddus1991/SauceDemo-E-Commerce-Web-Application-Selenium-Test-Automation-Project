package AllPages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCart extends LoginPage {
    @FindBy(css = "a[id='item_4_title_link'] div[class='inventory_item_name ']")
    public WebElement SelectProduct;
    @FindBy(css = "#add-to-cart")
    public WebElement AddProduct1;
    @FindBy(css="a[aria-label='Cart, 1 items']")
     public WebElement CartBadge;
    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Bike Light']")
    public WebElement BikeLight;
    @FindBy(css = "#back-to-products")
    public WebElement BackToProduct;
    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Bolt T-Shirt']")
    public WebElement TShirt;
    @FindBy(xpath = "//div[normalize-space()='Sauce Labs Fleece Jacket']")
    public WebElement Jacket;
    @FindBy(css="a[aria-label='Cart, 3 items']")
    public WebElement CartBadge3;
    @FindBy(css = "#remove-sauce-labs-bike-light")
    public WebElement RemoveItem;
    @FindBy(css="a[aria-label='Cart, 2 items']")
    public WebElement CartBadge4;
    @FindBy(css="#continue-shopping")
    public WebElement ContinueShopping;

 public AddToCart(WebDriver driver , ExtentTest test){
     super(driver, test);
     PageFactory.initElements(driver,this);
 }
    public AddToCart(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }


    public void AddItemInput() throws InterruptedException {
        if (test != null) test.info("Select product item");
       SelectProduct.click();
        Thread.sleep(2000);
        if (test != null) test.info("Add to Cart");
        AddProduct1.click();
        Thread.sleep(2000);
        if (test != null) test.info("Open cart page");
        CartBadge.click();
        Thread.sleep(2000);

    }
    public  void AddItem3() throws InterruptedException {
     if(test!= null) test.info("Select Bike Light");
     BikeLight.click();
     Thread.sleep(2000);
     if (test != null) test.info("Click Cart button");
     AddProduct1.click();
        Thread.sleep(2000);
     if (test!= null) test.info("Click Back to product");
     BackToProduct.click();
        Thread.sleep(2000);
     if (test != null) test.info("Select T-shirt");
     TShirt.click();
        Thread.sleep(2000);
     if (test != null) test.info("Click Cart button");
     AddProduct1.click();
        Thread.sleep(2000);
     if (test!= null) test.info("Click Back to product");
     BackToProduct.click();
        Thread.sleep(2000);
     if(test!= null) test.info("select Jacket");
     Jacket.click();
        Thread.sleep(2000);
     if (test!=null) test.info("Click  Cart button");
     AddProduct1.click();
        Thread.sleep(2000);

        if (test != null) test.info("Open cart page");
        CartBadge3.click();
        Thread.sleep(2000);

    }

    public  void RemoveItem1() throws InterruptedException {
        if(test!= null) test.info("Select Bike Light");
        BikeLight.click();
        Thread.sleep(2000);
        if (test != null) test.info("Click Cart button");
        AddProduct1.click();
        Thread.sleep(2000);
        if (test!= null) test.info("Click Back to product");
        BackToProduct.click();
        Thread.sleep(2000);
        if (test != null) test.info("Select T-shirt");
        TShirt.click();
        Thread.sleep(2000);
        if (test != null) test.info("Click Cart button");
        AddProduct1.click();
        Thread.sleep(2000);
        if (test!= null) test.info("Click Back to product");
        BackToProduct.click();
        Thread.sleep(2000);
        if(test!= null) test.info("select Jacket");
        Jacket.click();
        Thread.sleep(2000);
        if (test!=null) test.info("Click  Cart button");
        AddProduct1.click();
        Thread.sleep(2000);

        if (test != null) test.info("Open cart page");
        CartBadge3.click();
        Thread.sleep(2000);
        if(test!= null) test.info("Remove item 1");
        RemoveItem.click();
        Thread.sleep(2000);

    }

    public  void ContinueShopping() throws InterruptedException {
        if(test!= null) test.info("Select Bike Light");
        BikeLight.click();
        Thread.sleep(2000);
        if (test != null) test.info("Click Cart button");
        AddProduct1.click();
        Thread.sleep(2000);
        if (test!= null) test.info("Click Back to product");
        BackToProduct.click();
        Thread.sleep(2000);
        if (test != null) test.info("Select T-shirt");
        TShirt.click();
        Thread.sleep(2000);
        if (test != null) test.info("Click Cart button");
        AddProduct1.click();
        Thread.sleep(2000);
        if (test!= null) test.info("Click Back to product");
        BackToProduct.click();
        Thread.sleep(2000);
        if(test!= null) test.info("select Jacket");
        Jacket.click();
        Thread.sleep(2000);
        if (test!=null) test.info("Click  Cart button");
        AddProduct1.click();
        Thread.sleep(2000);

        if (test != null) test.info("Open cart page");
        CartBadge3.click();
        Thread.sleep(2000);
        if(test!= null) test.info("Remove item 1");
        RemoveItem.click();
        Thread.sleep(2000);
        if(test!=null) test.info("Click to continue shopping");
        ContinueShopping.click();
        Thread.sleep(2000);

    }
   public String GetCartCount(WebElement badgeElement){
       return badgeElement.getText().trim();
    }
}
