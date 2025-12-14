package BaseClass;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import Utils.SendEmailReport;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.cdimascio.dotenv.Dotenv;

public class Launch {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger logger = LogManager.getLogger(Launch.class);

    @BeforeMethod
    public void setup() {
        try {
            Dotenv dotenv = Dotenv.load();
            String baseUrl = dotenv.get("Pre_URL"); 

            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);

          
            String isCI = System.getenv("GITHUB_ACTIONS");
            if ("true".equals(isCI)) {
                logger.info("CI detected: applying headless Chrome options");
                options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage",//add new 
                        "--disable-gpu", "--window-size=1920,1080", "--disable-extensions", "--disable-plugins","--force-device-scale-factor=1");
            } else {
                logger.info("Local environment: using normal Chrome");
            }

            // Unique user data directory to avoid conflicts
            String uniqueDir = "/tmp/chrome-profile-" + Thread.currentThread().getId() + "-" + System.currentTimeMillis();
            options.addArguments("--user-data-dir=" + uniqueDir);

            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1920, 1080));

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            wait = new WebDriverWait(driver, Duration.ofSeconds(10)); Thread.sleep(2000);

            driver.get(baseUrl);
            
            logger.info("Navigated to: " + baseUrl);
        
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(webDriver ->
            ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState").equals("complete")
    );
    logger.info("Page fully loaded and document.readyState == 'complete'");
            
           
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
           
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

        } catch (Exception e) {
            logger.error("Setup failed: " + e.getMessage(), e);
            if (driver != null) driver.quit();
            throw new RuntimeException("Browser setup failed", e);
        }
    }

    @AfterMethod
    public void takeScreenshotOnFailure(ITestResult result) {
        if (driver != null && result.getStatus() == ITestResult.FAILURE) {
            try {
                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                TakesScreenshot ts = (TakesScreenshot) driver;
                File source = ts.getScreenshotAs(OutputType.FILE);

                String screenshotsDir = System.getProperty("user.dir") + File.separator + "target" + File.separator + "screenshots";
                File dir = new File(screenshotsDir);
                if (!dir.exists()) dir.mkdirs();

                String dest = screenshotsDir + File.separator + result.getName() + "_" + timestamp + ".png";
                FileUtils.copyFile(source, new File(dest));

                logger.info("Screenshot saved for failed test: " + result.getName());
            } catch (IOException e) {
                logger.error("Screenshot capture failed: " + e.getMessage(), e);
            }
        }
    }

    @AfterMethod
    public void teardown() {
        try {
            if (driver != null) {
                driver.quit();
                logger.info("Browser closed");
            }
        } catch (Exception e) {
            logger.error("Teardown failed: " + e.getMessage(), e);
        }
    }

    @AfterSuite
    public void sendMailReport() {
        try {
            SendEmailReport report = new SendEmailReport();
            report.sendReportByEmail();
            logger.info("Email Report Sent Successfully!");
        } catch (Exception e) {
            logger.error("Email sending failed: " + e.getMessage(), e);
        }
    }
}