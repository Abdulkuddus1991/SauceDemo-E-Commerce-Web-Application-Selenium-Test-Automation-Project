package Utility_resource;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UtilityFile {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {

            //  Step 1: Define file path FIRST
            String folderPath = "reports/";

            //  Step 2: Create File object
            java.io.File reportDir = new java.io.File(folderPath);

            //  Step 3: Check & create folder if missing
            if (!reportDir.exists()) {
                reportDir.mkdirs();
                System.out.println(" Folder created: " + reportDir.getAbsolutePath());
            } else {
                System.out.println(" Folder already exists");
            }

            //  Step 4: Create reporter with full path
            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(folderPath + "ExtentReport.html");

            //  Step 5: Configure report
            sparkReporter.config().setDocumentTitle("Automation Test Report");
            sparkReporter.config().setReportName("Selenium + TestNG Execution Report");
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");

            //  Step 6: Attach & set info
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Tester", "Abdul Kuddus");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", "window11");
        }
        return extent;
    }


    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // 📂 Get PROJECT ROOT dynamically — works on ANY computer
        String projectRoot = System.getProperty("user.dir");

        // 📸 Create screenshots folder path
        String screenshotDir = projectRoot + File.separator + "screenshots";

        // ✅ Create folder if it doesn't exist
        File dir = new File(screenshotDir);
        if (!dir.exists()) {
            dir.mkdirs();
            System.out.println("✅ Created screenshots folder: " + screenshotDir);
        }

        // 📸 Capture screenshot
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Full file path
        String fullFilePath = screenshotDir + File.separator + screenshotName + "_" + timestamp + ".png";
        File destination = new File(fullFilePath);

        try {
            FileHandler.copy(source, destination);
            System.out.println("📸 Screenshot saved: " + fullFilePath);
        } catch (IOException e) {
            System.out.println("❌ Error saving screenshot: " + e.getMessage());
        }

        // ✅ Return RELATIVE PATH — this is the KEY fix!
        // Extent Report needs path RELATIVE to your report HTML file
        return "../screenshots/" + screenshotName + "_" + timestamp + ".png";
    }

    }

