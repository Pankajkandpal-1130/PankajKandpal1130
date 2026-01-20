package Homepage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class CollegeHai_Latest_Updates_And_Notifications extends Launch {

    @Test
    public void clickonrightButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement validate = driver.findElement(
                By.xpath("//p[normalize-space(text()) = \"CollegeHai Latest Updates and Notifications\"]"));
        if (validate.isDisplayed()) {
            logger.info("Validate CollegeHai Latest updates And Notification" + validate);

        }

    }

    @Test
    public void validateTextSameOrMismatch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // Locate the element
        WebElement validate = driver
                .findElement(By.xpath("//p[normalize-space(text())='CollegeHai Latest Updates and Notifications']"));

        String actual = validate.getText().trim();

        String expected = "CollegeHai Latest Updates and Notifications";

        Assert.assertEquals(actual, expected,
                "Text mismatch! Expected: [" + expected + "] but found: [" + actual + "]");

        logger.info("Text matched successfully: " + actual);
    }

    @Test
    public void ValidaterightButtonworkable() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 100);");
        Thread.sleep(2000);

        for (int i = 0; i <= 5; i++) {
            driver.findElement(By.xpath(
                    "//div[@class='relative flex items-center']//button[@aria-label='Scroll right']//*[name()='svg']"
            )).click();
            Thread.sleep(500);
            logger.info("Right button clicked: " + (i + 1) + " time(s)");
        }

        logger.info(" ValidaterightButtonworkable executed successfully.");
    }

    @Test
    public void ValidateFirstclickRightButtonThenLeft() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 100);");
        Thread.sleep(2000);



        logger.info("Clicking right button 5 times...");
        for (int i = 0; i < 5; i++) {
            WebElement rightBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@aria-label='Scroll right']")));
            rightBtn.click();
            logger.info("Right button clicked: " + (i + 1));
            Thread.sleep(500);
        }

        logger.info("Clicking left button 5 times...");
        for (int j = 0; j < 5; j++) {
            WebElement leftBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@aria-label='Scroll left']")));
            leftBtn.click();
            logger.info("Left button clicked: " + (j + 1));
            Thread.sleep(500);
        }

        logger.info("Successfully clicked right 5 times and left 5 times.");
    }

    @Test
    public void PrintAlltheCoursesName() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 100);");
        Thread.sleep(2000);




        List<WebElement> coursesList = driver.findElements(
                By.xpath("//p[@class='line-clamp-2 pr-1 font-sans text-xs font-medium leading-4']")
        );


        for (WebElement course : coursesList) {
            logger.info(course.getText());
        }


        Assert.assertTrue(coursesList.size() > 0, "No courses found!");
    }



    @Test
    public void ValidateCoursesDynamically() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0, 100);");
        Thread.sleep(2000);

        String[] expectedCourses = {
                "CAT 2025: Act Fast to Apply for the Top MBA/PGDM Colleges in India, Registrations to End Soon",
                "MAT PBT 2025: Admit Card to be Available from Today, Know How and Where to Download & More",
                "RRB NTPC Undergraduate Answer Key 2025 Expected Soon: Check How to Download, Objection Process & Important Updates",
                "BHU UG Admission 2025: Spot Round 2 Allotment Cutoff Released, Make Payments Before the Last Date",
                "Top PGDM Colleges in Mumbai: Explore IIM Mumbai’s New ‘Artepreneur’ Course in Creative Leadership",
                "CAT 2025: Last Date to Register Extended, Know the New Date Now, Click Here",
                "MAT Registration 2025: Last Date to Apply Today, Check Details Here",
                "AIIMS NORCET 9 Admit Card to be Released Today: Check How to Download and More",
                "UPSC CDS II 2025 Exam: Click Here To Know About The Exam Date and Important Exam Day Guidelines",
                "IIMs Kashipur, Raipur, Ranchi, and Tiruchirappalli Announce Unified MBA Admission for 2026"
        };

        for (String course : expectedCourses) {
            List<WebElement> elements = driver.findElements(
                    By.xpath("//p[@class='line-clamp-2 pr-1 font-sans text-xs font-medium leading-4' and normalize-space(text())='" + course + "']")
            );

            if (elements.isEmpty()) {
                logger.warn("Course not found on UI today: {}", course);
            } else {
                logger.info("Course found on UI: {}", course);
            }
        }

        logger.info("Dynamic course validation completed. Missing courses are logged above.");
    }


    @Test
    public void ValidateAllCoursesClickable() {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));


        jse.executeScript("window.scrollBy(0, 50);");

        // Find all courses
        List<WebElement> allCourses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//a[@class='flex items-start gap-x-2']")
                )
        );

        logger.info("Total courses found: " + allCourses.size());

        for (int i = 0; i < allCourses.size(); i++) {
            try {
                // Re-fetch the element to avoid stale reference
                WebElement course = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("(//a[@class='flex items-start gap-x-2'])[" + (i + 1) + "]")
                        )
                );

                String courseName = course.getText();
                logger.info("Processing course: " + courseName);


                String courseUrl = course.getAttribute("href");
                logger.info("URL to open in new tab: " + courseUrl);


                jse.executeScript("window.open(arguments[0], '_blank');", courseUrl);

            } catch (Exception e) {
                logger.error("Failed to process course at index " + i + ": " + e.getMessage());
            }
        }
    }


    @Test
    public void ValidateAllTheMatchingurl() {


        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));


        Map<String, String> expectedMap = new LinkedHashMap<>();
        expectedMap.put("CAT 2025: Act Fast to Apply for the Top MBA/PGDM Colleges in India, Registrations to End Soon",
                "https://collegehai.com/news/cat-registration-2025-last-date-to-apply");
        expectedMap.put("BHU UG Admission 2025: Spot Round 2 Allotment Cutoff",
                "https://collegehai.com/news/bhu-ug-admission-2025-spot-round-2-allotment-cutoff");
        expectedMap.put("Top PGDM Colleges in Mumbai: IIM Artepreneur Course",
                "https://collegehai.com/news/top-pgdm-colleges-in-mumbai-iim-artepreneur-course");
        expectedMap.put("CAT 2025: Last Date to Register Extended",
                "https://collegehai.com/news/cat-2025-last-date-to-register-extended");
        expectedMap.put("MAT Registration 2025: Last Date to Apply",
                "https://collegehai.com/news/mat-registration-2025-last-date-to-apply");
        expectedMap.put("CAT 2025: Act Fast to Apply for the Top MBA/PGDM Colleges in India, Registrations to End Soon",
                "https://collegehai.com/news/cat-registration-2025-last-date-to-apply");
        expectedMap.put("AIIMS NORCET 9 Admit Card 2025 Download Link",
                "https://collegehai.com/news/aiims-norcet-9-admit-card-2025-download-link");
        expectedMap.put("UPSC CDS 2 2025 Exam Date & Guidelines",
                "https://collegehai.com/news/upsc-cds-2-2025-exam-date-guidelines");
        expectedMap.put("IIMS MBA Admission 2026: Kashipur, Raipur, Ranchi, Tiruchirappalli",
                "https://collegehai.com/news/iims-mba-admission-2026-kashipur-raipur-ranchi-tiruchirappalli");
        expectedMap.put("Telangana NEET UG 2025 Counselling KNRUHS Notification",
                "https://collegehai.com/news/telangana-neet-ug-2025-counselling-knruhs-notification");


        jse.executeScript("window.scrollBy(0, 50);");

        List<WebElement> allCourses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//a[@class='flex items-start gap-x-2']")
                )
        );

        logger.info("Total courses found: " + allCourses.size());

        for (WebElement course : allCourses) {
            try {
                String courseName = course.getText().trim();
                String courseUrl = course.getAttribute("href").trim();

                logger.info("Processing course: " + courseName);
                logger.info("URL to open in new tab: " + courseUrl);


                if (!expectedMap.containsKey(courseName)) {
                    logger.warn("Unexpected course found: " + courseName);
                    continue;
                }

                Assert.assertEquals(courseUrl, expectedMap.get(courseName),
                        "URL mismatch for course: " + courseName);


                jse.executeScript("window.open(arguments[0], '_blank');", courseUrl);

            } catch (Exception e) {
                logger.error("Failed to process course: " + e.getMessage());
                Assert.fail("Exception occurred for course: " + e.getMessage());
            }
        }


    }
    @Test

    public void Pagenotfound404() {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Scroll a bit to load elements
        jse.executeScript("window.scrollBy(0, 50);");

        // Find all courses
        List<WebElement> allCourses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//a[@class='flex items-start gap-x-2']")
                )
        );

        logger.info("Total courses found: " + allCourses.size());

        for (int i = 0; i < allCourses.size(); i++) {
            try {

                WebElement course = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("(//a[@class='flex items-start gap-x-2'])[" + (i + 1) + "]")
                        )
                );

                String courseName = course.getText();
                String courseUrl = course.getAttribute("href");
                logger.info("Processing course: " + courseName + " | URL: " + courseUrl);


                jse.executeScript("window.open(arguments[0], '_blank');", courseUrl);


                ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
                driver.switchTo().window(tabs.get(tabs.size() - 1));

                // Check if 404 error page is displayed
                boolean isError = driver.findElements(By.xpath("//h1[normalize-space(.)='ERROR']")).size() > 0;

                if (isError) {
                    logger.error("404 Error found on course: " + courseName + " | URL: " + courseUrl);
                    Assert.fail("404 Error found on course: " + courseName + " | URL: " + courseUrl);
                }


                driver.close();
                driver.switchTo().window(tabs.get(0));

            } catch (Exception e) {
                logger.error("Failed to process course at index " + i + ": " + e.getMessage());
                Assert.fail("Exception occurred while processing course: " + e.getMessage());
            }
        }
    }
}
