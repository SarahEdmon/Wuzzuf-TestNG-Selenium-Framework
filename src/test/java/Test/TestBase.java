package Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utilites.HelperClass;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TestBase {
    static WebDriver driver;
    protected static ExtentReports report;
    protected static ExtentTest reportTest;

    @BeforeSuite
    public void setUP(){
        report=new ExtentReports();
        ExtentSparkReporter spark=new ExtentSparkReporter(new File("Reports/report.html"));
        spark.config().setTheme(Theme.DARK);
        report.attachReporter(spark);

    }
    @BeforeMethod
    public void beforeMethod(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://wuzzuf.net/jobs/egypt");
    }

    @AfterMethod
    public void afterMethod() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
    @AfterSuite
    public void tearDown() throws IOException {
        report.flush();
        Desktop.getDesktop().open(new File("Reports/report.html"));

    }
    public static void reporter(String status, String stepDetail) throws InterruptedException {
        Thread.sleep(2000);
        String base64Screenshot;
        try {
            base64Screenshot = HelperClass.capture(driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (status.equalsIgnoreCase("pass")) {
            reportTest.pass(stepDetail, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
        } else if (status.equalsIgnoreCase("fail")) {
            reportTest.fail(stepDetail, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
        } else if (status.equalsIgnoreCase("info")) {
            reportTest.info(stepDetail);
        } else if (status.equalsIgnoreCase("Warning")) {
            reportTest.warning(stepDetail);
        }
    }
}
