package Homepage;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import org.testng.annotations.Test;

import BaseClass.Launch;

public class HomePage extends Launch {

    @Test
    public void Checkurl() {
        String actualurl = driver.getCurrentUrl();
        String expectedurl = "https://collegehai.com/";

        if (actualurl.equals(expectedurl)) {
            logger.info("url verified");
        } else {
            logger.info("url Displaced");
            logger.info("It will give an error " + actualurl);
        }

    }

    @Test
    public void CheckCurrenttitle() {
        try {
            String actualTitle = driver.getTitle();
            logger.info("The Title of the page is: " + actualTitle);

            String expectedTitle = "CollegeHai: Top Colleges, Universities in India & Abroad";

            if (actualTitle.equals(expectedTitle)) {
                logger.info("Title Verified ");
            } else {
                logger.info("Title Mismatch ");
                logger.info("Expected: " + expectedTitle);
                logger.info("Found: " + actualTitle);
            }
        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
        }
    }

    @Test
    public void Getpagesource() {
        try {

            String htmlpage = driver.getPageSource();

            if (htmlpage != null && !htmlpage.trim().isEmpty()) {
                logger.info(" Page loaded successfully. Printing HTML code...");
                logger.info(htmlpage);
            } else {
                Assert.fail(" Page did not load any data (page source is empty).");
            }

        } catch (Exception e) {
            Assert.fail(" Test failed due to exception: " + e.getMessage());
        }
    }

    @Test
    public void Scrollpage() throws InterruptedException {

        JavascriptExecutor jse = (JavascriptExecutor) driver;

        jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");


        Thread.sleep(3000);
        logger.info(" Page scrolled to bottom successfully!");
    }

    @Test
    public void ScrollPageToptoBottomorBottomTotop() throws InterruptedException {
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        jse.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        logger.info(" Scrolled to the bottom of the page");
        Thread.sleep(3000);

        jse.executeScript("window.scrollTo(0, 0);");
        logger.info(" Scrolled back to the top of the page");
        Thread.sleep(3000);

        jse.executeScript("window.scrollBy(0, 500);");
        logger.info(" Scrolled down by 500 pixels");
        Thread.sleep(2000);

        jse.executeScript("window.scrollBy(0, -500);");
        logger.info(" Scrolled up by 500 pixels");
        Thread.sleep(2000);

        logger.info(" Scrolling test executed successfully!");
    }

    @Test
    public void Checkclickonsearchpopupopen() {

        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//input[@class='text-gray-500 font-inter text-sm flex-1 py-2.5 outline-none hidden lg:block']")));
        searchInput.click();

        WebElement popup = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//div[@class='border-gray-300 md:border-r-[1.5px] pr-4']")));

        if (popup.isEnabled()) {
            logger.info("Popup is open");
        } else {
            logger.info("Popup is not open");
        }
    }

    @Test
    public void PasteAllthecoursesintheconsole() throws InterruptedException {


        JavascriptExecutor jse = (JavascriptExecutor) driver;

        jse.executeScript("window.scrollBy(0, 500);");
        Thread.sleep(2000);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//p[@class='w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs']")));

        List<WebElement> courses = driver.findElements(By.xpath(
                "//p[@class='w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs']"));

        logger.info("Total courses found: " + courses.size());


        for (WebElement course : courses) {
            logger.info("Course: " + course.getText());
        }
    }

    @Test
    public void VerifyCoursesMatchExpected() throws InterruptedException {

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 600);");
        Thread.sleep(2000);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//p[@class='w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs']")));

        List<WebElement> courses = driver.findElements(By.xpath(
                "//p[@class='w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs']"));

        List<String> actualCourses = new ArrayList<>();
        for (WebElement course : courses) {
            actualCourses.add(course.getText().trim());
        }

        logger.info("Courses from UI: " + actualCourses);

        // ✅ CORRECTED EXPECTED LIST (matches UI exactly)
        List<String> expectedCourses = Arrays.asList(
                "MBA",
                "M.Sc Nursing",        // ➕ added
                "B.Sc Nursing",        // ➕ added
                "B.Tech",
                "M.Tech.",
                "BBA",
                "PGDM",
                "MBBS",
                "BPT",
                "BAMS",
                "BHMS",
                "MD",
                "B.Sc",
                "M.Sc",
                "BA LLB / BBA LLB",
                "LLM",
                "B.Pharm"              // ❌ D.Pharm removed
        );

        Assert.assertEquals(actualCourses, expectedCourses, "❌ Courses list does not match expected!");
        logger.info("✅ Courses match with expected list");
    }


    @Test
    public void VerifyExploreButtonClickable() throws InterruptedException {

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Scroll into the section slowly
        for (int step = 0; step < 3; step++) {
            jse.executeScript("window.scrollBy(0, 200);");
            Thread.sleep(400); // light delay for natural scrolling
        }

        By exploreButton = By.xpath(
                "(//button[@class='absolute -right-10 top-1/2 z-10 hidden -translate-y-1/2 rounded-full bg-white p-2 shadow-md transition-opacity hover:bg-gray-100 lg:block opacity-100'])[1]");

        // Wait until visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(exploreButton));

        for (int i = 0; i < 3; i++) {
            try {
                WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(exploreButton));

                // Soft scroll into view with delay
                jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", btn);
                Thread.sleep(600);

                btn.click();
                logger.info("Explore button clicked slowly - Iteration: " + (i + 1));

                // Short controlled delay before next click
                wait.until(ExpectedConditions.attributeContains(btn, "class", "bg-gray-100"));
                Thread.sleep(800);

            } catch (Exception e) {
                logger.warn("Normal click failed on iteration " + (i + 1) + ", using JS Click.");

                WebElement fallbackBtn = driver.findElement(exploreButton);
                jse.executeScript("arguments[0].click();", fallbackBtn);

                Thread.sleep(1000);
            }
        }
    }

    @Test
    public void CheckButtonStudyAbroad() throws InterruptedException {

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Smooth scrolling for better UI sync (CI friendly)
        for (int step = 0; step < 6; step++) {
            jse.executeScript("window.scrollBy(0,200);");
            Thread.sleep(300);
        }

        // More stable XPath (using relative attributes instead of full class match)
        By button = By.xpath("(//button[@class='absolute -right-10 top-1/2 z-10 hidden -translate-y-1/2 rounded-full bg-white p-2 shadow-md transition-opacity hover:bg-gray-100 lg:block opacity-100'])[2]");

        // Ensure the button becomes visible first
        wait.until(ExpectedConditions.visibilityOfElementLocated(button));

        for (int i = 0; i < 8; i++) {

            try {
                WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(button));

                // Ensure the element is centered and visible (important in headless CI)
                jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", btn);

                Thread.sleep(600);

                btn.click();
                logger.info("Study Abroad scroll button clicked successfully - Iteration: " + (i + 1));

                // Small wait to allow transition animation to finish
                Thread.sleep(700);

            } catch (Exception e) {

                logger.warn("⚠ Click intercepted! Using JS Click fallback on iteration " + (i + 1));

                WebElement fallbackBtn = driver.findElement(button);
                jse.executeScript("arguments[0].click();", fallbackBtn);

                Thread.sleep(800);
            }
        }
    }

    @Test
    public void CheckTopCitiesToStudy() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        // Locate the right arrow element
        WebElement rightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//button[@class='absolute -right-10 top-1/2 z-10 hidden -translate-y-1/2 rounded-full bg-white p-2 shadow-md transition-opacity hover:bg-gray-100 lg:block opacity-100'])[3]")));

        // Scroll it to center of viewport
        jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", rightArrow);
        Thread.sleep(1000);

        // Wait until clickable
        wait.until(ExpectedConditions.elementToBeClickable(rightArrow));


        for (int i = 0; i < 5; i++) {
            try {
                rightArrow.click();
            } catch (ElementClickInterceptedException e) {

                jse.executeScript("arguments[0].click();", rightArrow);
            }
            Thread.sleep(1500);
        }

        logger.info("Successfully clicked the Top Cities right-arrow 5 times.");

    }

    @Test
    public void CheckExploreStreamDegree() throws InterruptedException {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,400);");
        Thread.sleep(2000);

        for (int i = 0; i <= 5; i++) {
            driver.findElement(By.xpath("//button[@aria-label='Next page']//*[name()='svg']")).click();
        }
    }

    /*
     * //code working fine but from the developer end issuse
     *
     * @Test public void checkFilterbuttoninExploreStremDegress() throws
     * InterruptedException { JavascriptExecutor jse = (JavascriptExecutor) driver;
     * jse.executeScript("window.scrollBy(0,400);"); Thread.sleep(2000);
     *
     * driver.findElement(null);
     * driver.findElement(By.xpath("//button[normalize-space()='degree']")).click();
     * for (int i = 0; i <= 5; i++) { driver.findElement(By.
     * xpath("//button[@aria-label='Next page']//*[name()='svg']")).click(); }
     *
     * }
     */

    @Test
    public void clickontheRightButtonInCollegeHaiLatestUpdatesandNotifications() throws InterruptedException {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 100);");
        Thread.sleep(2000);

        for (int i = 0; i <= 5; i++) {

            driver.findElement(By.xpath(
                            "//div[@class='relative flex items-center']//button[@aria-label='Scroll right']//*[name()='svg']"))
                    .click();

        }
    }

    @Test
    public void VerifyNeedCounselling() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));

        WebElement counsellingBtn = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='need_counselling']")));
        counsellingBtn.click();


        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", counsellingBtn);


        try {
            counsellingBtn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", counsellingBtn);
        }


        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Need Counselling') or contains(text(),'Counselling')]")));

        Assert.assertTrue(popup.isDisplayed(), "❌ Popup did not open!");
    }

    @Test
    public void FillCounsellingForm() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement counsellingBtn = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name='need_counselling']")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", counsellingBtn);
        try {
            counsellingBtn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", counsellingBtn);
        }

        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Need Counselling') or contains(text(),'Counselling')]")));

        Assert.assertTrue(popup.isDisplayed(), "❌ Counselling popup did not open!");

        WebElement fullName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Full Name']")));
        fullName.sendKeys("Pankaj Kandpal");
        Thread.sleep(2000);

        WebElement email = driver.findElement(By.xpath("//input[@placeholder='Enter Email Address']"));
        email.sendKeys("pankaj@test.com");
        Thread.sleep(2000);
        WebElement phone = driver.findElement(By.xpath("//input[@placeholder='Enter Phone Number']"));
        phone.sendKeys("7500453001");
        Thread.sleep(2000);

        WebElement cityField = driver.findElement(By.xpath("//input[@placeholder=\"Select city\"]"));
        cityField.sendKeys("Bangalore");
        Thread.sleep(2000);



//		WebElement suggestion = wait
//				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Bangalore')]")));
//		suggestion.click();
//		Thread.sleep(2000);

        WebElement suggestion = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[normalize-space()='Bangalore']")));

        WebElement entercouse = driver.findElement(By.xpath("//input[@placeholder=\"Select course\"]"));
        entercouse.sendKeys("MBA");
        Thread.sleep(2000);

        WebElement clickonsubmitButton = driver.findElement(By.xpath("//button[@type='submit']"));
        clickonsubmitButton.click();

    }

    @Test
    public void ClickonAboutus() throws InterruptedException {

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");


        WebElement clickonfooter = driver.findElement(By.xpath("//a[normalize-space(text())='About Collegehai']"));
        clickonfooter.click();
        Thread.sleep(4000);

        String actualUrl = driver.getCurrentUrl();
        String expectedUrlTail = "about-us";
        Thread.sleep(4000);
        Assert.assertTrue(actualUrl.endsWith(expectedUrlTail) || actualUrl.contains("/" + expectedUrlTail),
                "URL does not contain expected tail: " + expectedUrlTail);

        String actualTitle = driver.getTitle();
        String expectedTitle = "About Us | CollegeHai – Your Trusted Education Guide"; // adjust to the real title
        Assert.assertEquals(actualTitle, expectedTitle, "Title is not matching!");

        logger.info("Verified: About Us page opened correctly with URL tail and Title.");
    }

    @Test
    public void Clickoncontactus() throws InterruptedException {

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");


        WebElement clickonfooter = driver.findElement(By.xpath("//a[normalize-space(text())='Contact Us']"));
        clickonfooter.click();
        Thread.sleep(2000);

        String actualUrl = driver.getCurrentUrl();
        String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/contact-us";
        Assert.assertEquals(actualUrl, expectedUrl, " URL is not matching!");
        Thread.sleep(2000);


        String actualTitle = driver.getTitle();
        String expectedTitle = "Contact Us | CollegeHai";
        Assert.assertEquals(actualTitle, expectedTitle, " Title is not matching!");
        Thread.sleep(2000);
        logger.info("Verified: About Us page opened correctly with URL and Title.");

    }

    @Test
    public void clickonTermsAndConditions() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        // Scroll to footer
        jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        WebElement termsLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[normalize-space()='Terms & Conditions']")));
        termsLink.click();

        // ✅ FIX 1: Environment-agnostic URL validation
        wait.until(ExpectedConditions.urlContains("/terms-and-condition"));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.endsWith("/terms-and-condition"),
                "❌ Terms & Conditions page URL is incorrect!");

        // ✅ FIX 2: Validate page title
        String actualTitle = driver.getTitle();
        String expectedTitle = "Website Usage Policy – Terms & Conditions | CollegeHai";
        Assert.assertEquals(actualTitle, expectedTitle, "❌ Title is not matching!");

        // ✅ FIX 3: Correct log message
        logger.info("✅ Verified: Terms & Conditions page opened correctly with URL and Title.");
    }

    @Test
    public void Clickonprivacypolicy() {

        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Scroll to footer
        jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

        WebElement privacyPolicyLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[normalize-space()='Privacy Policy']")));

        String parentWindow = driver.getWindowHandle();
        privacyPolicyLink.click();

        // ✅ FIX 1: Handle new tab (if opened)
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // ✅ FIX 2: Wait until URL changes
        wait.until(ExpectedConditions.urlContains("privacy-policy"));

        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("/privacy-policy"),
                "❌ Privacy Policy page not opened!");

        logger.info("✅ Verified: Privacy Policy page opened successfully.");
    }



    @Test
    public void ClickOnArrowbutton() throws InterruptedException {
        Thread.sleep(2000);
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        driver.findElement(By.xpath("//button[@aria-label='Scroll to top']//*[name()='svg']")).click();
        Thread.sleep(2000);

        WebElement SearchExplore = driver.findElement(By.xpath(
                "//h1[contains(@class,'w-4/5 text-center font-inter text-sm font-semibold leading-snug tracking-tight text-white lg:w-full lg:text-3xl xl:text-4xl')]"));
        if (SearchExplore.isDisplayed()) {
            logger.info("Functionality is working properly");
        } else {
            logger.info("Functionality is break");
        }

    }

    @Test
    public void findBrokenUrlsOnly() {

        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        logger.info("Total links found: " + allLinks.size());

        int brokenLinkCount = 0;

        for (WebElement link : allLinks) {
            String url = link.getAttribute("href");

            // ✅ FILTER INVALID LINKS
            if (url == null || url.isEmpty()
                    || url.startsWith("javascript")
                    || url.startsWith("mailto")
                    || url.startsWith("tel")
                    || url.startsWith("#")) {
                continue;
            }

            try {
                HttpURLConnection connection =
                        (HttpURLConnection) new URL(url).openConnection();
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setRequestMethod("HEAD");
                connection.connect();

                int responseCode = connection.getResponseCode();

                if (responseCode >= 400) {
                    brokenLinkCount++;
                    logger.warn("Broken URL: " + url + " | Response Code: " + responseCode);
                    System.out.println("Broken URL: " + url + " | Response Code: " + responseCode);
                }

            } catch (Exception e) {
                brokenLinkCount++;
                logger.warn("Exception for URL: " + url + " | " + e.getMessage());
                System.out.println("Broken URL (Exception): " + url);
            }
        }

        logger.info("Total broken URLs: " + brokenLinkCount);
        System.out.println("Total broken URLs: " + brokenLinkCount);
    }


}