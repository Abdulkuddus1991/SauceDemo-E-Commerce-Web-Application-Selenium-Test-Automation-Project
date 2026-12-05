package MainPage;

import Utility_resource.UtilityFile;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BasePage {

    public WebDriver driver;
    public static ExtentReports extent;
    public ExtentTest test;
    public String suiteName;

    @BeforeSuite(alwaysRun = true)
    @Parameters("suiteName")
    public void beforeSuite(String suiteNameParam) {
        suiteName = suiteNameParam;
        //  Use YOUR UtilityFile — no duplicate code!
        extent = UtilityFile.getInstance();
        //  Optional: Update suite name in report
        extent.setSystemInfo("Test Suite", suiteName);
        System.out.println(" Suite Started: " + suiteName);
    }

    //  One simple helper method — keeps your test code clean
    public void startTest(String testName, String description) {
        test = extent.createTest(testName, description);
        test.info("Test started");
    }

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();//Disable Chrome Pop-ups(Password save/breach Alert
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("credentials_enable_service", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-save-password-bubble");

        //need for GitHub Action for executing test

        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);  // ← This line was missing = NullPointerException!
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        if (extent != null) {
            extent.flush();
            System.out.println("Report Saved  Check 'reports' folder");
        }
        System.out.println(" Suite Finished: " + suiteName);
    }


    }


