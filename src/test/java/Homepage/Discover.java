package Homepage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

import BaseClass.Launch;

public class Discover extends Launch {

    @Test
    public void HoverintoDiscover() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement hoverintodiscover = driver.findElement(By.xpath(
                "//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
        Actions action = new Actions(driver);
        action.moveToElement(hoverintodiscover).build().perform();

        if (hoverintodiscover.isEnabled()) {
            logger.info("Discover button is Displayed");
        } else {
            logger.info("Discover page is not visible");
        }

    }

    @Test
    public void ValidateAllTheCourses() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        /* ---------- STEP 1: Locate Discover menu ---------- */
        By discoverLocator = By.xpath("//*[normalize-space()='Discover']");

        WebElement discoverBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(discoverLocator)
        );

        js.executeScript("arguments[0].scrollIntoView(true);", discoverBtn);

        Assert.assertTrue(discoverBtn.isDisplayed(),
                "Discover button not displayed");

        logger.info("Discover button is visible");

        /* ---------- STEP 2: Hover (React-safe JS hover) ---------- */
        js.executeScript(
                "arguments[0].dispatchEvent(new MouseEvent('mouseover', {bubbles:true}));",
                discoverBtn
        );

        logger.info("Hovered on Discover menu");

        /* ---------- STEP 3: WAIT DIRECTLY FOR COURSE ITEMS ---------- */
        By coursesLocator = By.xpath(
                "//li[contains(@class,'max-w-36') and normalize-space()]"
        );

        List<WebElement> courses = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(coursesLocator, 0)
        );

        Assert.assertFalse(courses.isEmpty(),
                "No courses found under Discover");

        logger.info("Found " + courses.size() + " courses under Discover");

        /* ---------- STEP 4: Log course names ---------- */
        for (WebElement course : courses) {
            String courseName = course.getText().trim();
            logger.info("Course: " + courseName);
        }

        logger.info("ValidateAllTheCourses completed successfully");
    }

    @Test
    public void ValidateAllCoursesUnderDiscover() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Actions actions = new Actions(driver);

        // ---------- STEP 1: Find Discover Menu ----------
        By discoverLocator = By.xpath("//*[normalize-space()='Discover']");
        WebElement discoverBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(discoverLocator)
        );

        Assert.assertTrue(discoverBtn.isDisplayed(), "Discover button not visible");
        logger.info("Discover button is visible");

        // ---------- STEP 2: Hover using Actions ----------
        actions.moveToElement(discoverBtn).perform();
        logger.info("Hovered on Discover menu");

        // ---------- STEP 3: Wait for courses dropdown to appear ----------
        By coursesLocator = By.xpath("//li[contains(@class,'max-w-36') and normalize-space()]");
        List<WebElement> courses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(coursesLocator)
        );

        Assert.assertFalse(courses.isEmpty(), "No courses found under Discover");

        logger.info("Found " + courses.size() + " courses under Discover");

        // ---------- STEP 4: Log course names ----------
        for (WebElement course : courses) {
            logger.info("Course: " + course.getText().trim());
        }
    }


    @Test
    public void ExtractCourseUrls() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // STEP 1: Find Discover menu (presence is enough)
        WebElement discoverBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[normalize-space()='Discover']"))
        );

        // STEP 2: Trigger REAL hover via JS (React-compatible)
        js.executeScript("""
        const event = new MouseEvent('mouseover', {
            view: window,
            bubbles: true,
            cancelable: true
        });
        arguments[0].dispatchEvent(event);
    """, discoverBtn);

        // STEP 3: Wait for dropdown links
        List<WebElement> courseLinks = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//a[contains(@href,'study')]"))
        );

        logger.info("Extracted course URLs:");

        for (WebElement link : courseLinks) {
            String name = link.getText().trim();
            String url = link.getAttribute("href");
            logger.info(name + " -> " + url);
        }
    }

    @Test
    public void validateDiscoverUrls() {
        Actions action = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement discoverBtn = driver.findElement(By.xpath(
                "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
        action.moveToElement(discoverBtn).perform();

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
                "//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']/a")));

        List<WebElement> courseLinks = driver.findElements(By.xpath(
                "//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']/a"));

        List<String> actualUrls = new ArrayList<>();
        for (WebElement link : courseLinks) {
            actualUrls.add(link.getAttribute("href").trim());
        }

        List<String> expectedUrls = Arrays.asList(
                "https://collegehai-ui-preprod.makunaiglobal.ai/study-abroad",
                "https://collegehai-ui-preprod.makunaiglobal.ai/colleges-in-india", "https://collegehai-ui-preprod.makunaiglobal.ai/exams",
                "https://collegehai-ui-preprod.makunaiglobal.ai/courses", "https://collegehai-ui-preprod.makunaiglobal.ai/online-colleges-in-india",
                "https://collegehai-ui-preprod.makunaiglobal.ai/institutes/institutes-in-india");

        logger.info(" Expected URLs: " + expectedUrls);
        logger.info(" Actual URLs: " + actualUrls);

        Assert.assertEquals(actualUrls, expectedUrls,
                " URL mismatch! Either a new URL came from backend or some URL is missing.");
    }

    @Test
    public void VerifyAllTextsAreAligned() {

        WebElement discoverBtn = driver.findElement(By.xpath(
                "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));

        Actions action = new Actions(driver);
        action.moveToElement(discoverBtn).perform();

        driver.findElement(By.xpath(
                        "(//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b'])[1]"))
                .click();

        List<WebElement> paragraphs = driver.findElements(By.xpath("//h1[normalize-space(text())=\"Explore Abroad\"]"));

        int expectedX = paragraphs.get(0).getLocation().getX();

        for (WebElement para : paragraphs) {
            int actualX = para.getLocation().getX();

            logger.info("Checking text: " + para.getText());
            logger.info("Expected : " + expectedX + " | Found : " + actualX);

            Assert.assertTrue(Math.abs(actualX - expectedX) <= 2, " Alignment broken Text '" + para.getText()
                    + "' starts at X=" + actualX + " instead of around " + expectedX);
        }
    }

}
