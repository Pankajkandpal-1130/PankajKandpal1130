package Homepage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class ExploreCourses extends Launch {

    @Test
    public void ValidateExploreCourses() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");

        Thread.sleep(2000);

        WebElement validateTest = driver.findElement(
                By.xpath("//h2[@class='text-primary text-xl lg:text-2xl 2xl:text-3xl font-semibold mb-3 mx-3']"));

        String actualText = validateTest.getText();
        String expectedText = "Explore Courses";

        logger.info("Text is visible: " + actualText);

        Assert.assertEquals(actualText, expectedText, "The Explore Courses heading text does not match!");
    }

    @Test
    public void ValidateRightOrLeftButton() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;

        // Scroll down
        jse.executeScript("window.scrollBy(0,1800);");

        // Your original locators
        By rightArrow = By.xpath(
                "(//div[contains(@class,'relative') and contains(@class,'mb-10')]//button[@aria-label='Scroll right'])[2]"
        );

        By leftArrow = By.xpath(
                "(//div[contains(@class,'relative') and contains(@class,'mb-10')]//button[contains(@class,'-left-10')])[2]"
        );

        // Ensure right arrow is clickable
        wait.until(ExpectedConditions.elementToBeClickable(rightArrow));

        // Scroll Right slowly 15 times
        for (int i = 0; i < 15; i++) {
            slowClick(wait, rightArrow, 350);   // slow click (350 ms gap)
        }

        // Ensure left arrow is clickable
        wait.until(ExpectedConditions.elementToBeClickable(leftArrow));

        // Scroll Left slowly 15 times
        for (int j = 0; j < 5; j++) {
            slowClick(wait, leftArrow, 350);    // slow click (350 ms gap)
        }
    }

    @Test
    public void printAlltheCourses() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");

        Thread.sleep(2000);
        List<WebElement> allcourses = driver
                .findElements(By.xpath("//div[@class=\"flex items-center justify-between gap-x-4 px-4 pb-2 pt-3\"]"));

        logger.info("List of all courses:");
        for (WebElement course : allcourses) {
            logger.info(course.getText());

        }

    }

    @Test
    public void CompareAllthePrintcoursesExpectedorNot() throws InterruptedException {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");


        Thread.sleep(2000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        List<WebElement> courseContainers = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                By.xpath("//div[@class='flex items-center justify-between gap-x-4 px-4 pb-2 pt-3']")));

        Set<String> actualCourses = new HashSet<>();
        for (WebElement container : courseContainers) {
            String text = container.getText().trim();
            String[] lines = text.split("\\r?\\n");
            actualCourses.addAll(Arrays.asList(lines));
        }

        Set<String> expectedCourses = new HashSet<>(Arrays.asList(
                "B.Tech", "Bachelor's", "MBA", "Masters", "M.Tech.", "BBA", "PGDM", "Diploma",
                "MBBS", "BPT", "BAMS", "BHMS", "MD", "B.Sc", "M.Sc", "BA LLB / BBA LLB",
                "LLM", "B.Pharm", "D.Pharm"
        ));

        // Check if both sets are equal (ignores order)
        Assert.assertEquals(actualCourses, expectedCourses, "Courses mismatch");

        // Optional: log matched courses
        actualCourses.forEach(course -> logger.info("Found course: " + course));
    }



    @Test
    public void clickCoursesInNewTab() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");
        String mainWindow = driver.getWindowHandle();


        List<WebElement> buttons = driver.findElements(By.xpath("//a[normalize-space(.)='Know more']"));

        for (int i = 0; i < buttons.size(); i++) {

            buttons = driver.findElements(By.xpath("//a[normalize-space(.)='Know more']"));
            WebElement button = buttons.get(i);


            long yPosition = ((Number) jse
                    .executeScript("return arguments[0].getBoundingClientRect().top + window.scrollY;", button))
                    .longValue();


            jse.executeScript("window.open(arguments[0].href,'_blank');", button);
            Thread.sleep(1000);

            Set<String> windows = driver.getWindowHandles();
            for (String w : windows) {
                if (!w.equals(mainWindow)) {
                    driver.switchTo().window(w);
                    break;
                }
            }


            logger.info("Opened page title: " + driver.getCurrentUrl());


            driver.close();


            driver.switchTo().window(mainWindow);


            jse.executeScript("window.scrollTo(0, arguments[0]);", yPosition);
            Thread.sleep(500);
        }
    }

    @Test
    public void VerifyCourseLinks() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");

        List<WebElement> buttons = driver.findElements(By.xpath("//a[normalize-space(.)='Know more']"));


        List<String> actualUrls = new ArrayList<>();
        for (WebElement button : buttons) {
            actualUrls.add(button.getAttribute("href"));
        }


        List<String> expectedUrls = new ArrayList<>();
        expectedUrls.add("https://collegehai.com/courses/b-tech/course-info");
        expectedUrls.add("https://collegehai.com/courses/mba/course-info");
        expectedUrls.add("https://collegehai.com/courses/m-tech/course-info");
        expectedUrls.add("https://collegehai.com/courses/bba/course-info");
        expectedUrls.add("https://collegehai.com/courses/pgdm/course-info");
        expectedUrls.add("https://collegehai.com/courses/mbbs/course-info");
        expectedUrls.add("https://collegehai.com/courses/bpt/course-info");
        expectedUrls.add("https://collegehai.com/courses/bams/course-info");
        expectedUrls.add("https://collegehai.com/courses/bhms/course-info");
        expectedUrls.add("https://collegehai.com/courses/md/course-info");
        expectedUrls.add("https://collegehai.com/courses/b-sc/course-info");
        expectedUrls.add("https://collegehai.com/courses/m-sc/course-info");
        expectedUrls.add("https://collegehai.com/courses/ba-llb-bba-llb/course-info");
        expectedUrls.add("https://collegehai.com/courses/llm/course-info");
        expectedUrls.add("https://collegehai.com/courses/b-pharm/course-info");
        expectedUrls.add("https://collegehai.com/courses/d-pharm/course-info");

        // Compare actual vs expected URLs
        boolean allMatch = true;
        for (int i = 0; i < expectedUrls.size(); i++) {
            String expected = expectedUrls.get(i);
            String actual = (i < actualUrls.size()) ? actualUrls.get(i) : "MISSING";

            if (expected.equals(actual)) {
                logger.info("Match: " + actual);
            } else {
                logger.info(" Mismatch: Expected -> " + expected + " | Actual -> " + actual);
                allMatch = false;
            }
        }

        Assert.assertTrue(allMatch, "Some course URLs did not match expected values.");
    }

    @Test
    public void ValidateIfUrlNotFound() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");
        String mainWindow = driver.getWindowHandle();

        // Get the list of "Know more" buttons
        List<WebElement> buttons = driver.findElements(By.xpath("//a[normalize-space(.)='Know more']"));

        for (int i = 0; i < buttons.size(); i++) {
            try {

                buttons = driver.findElements(By.xpath("//a[normalize-space(.)='Know more']"));
                WebElement button = buttons.get(i);


                jse.executeScript("window.open(arguments[0].href,'_blank');", button);
                Thread.sleep(1000);


                Set<String> windows = driver.getWindowHandles();
                for (String w : windows) {
                    if (!w.equals(mainWindow)) {
                        driver.switchTo().window(w);
                        break;
                    }
                }


                List<WebElement> errorElements = driver.findElements(By.xpath("//h1[normalize-space(.)='ERROR']"));
                if (!errorElements.isEmpty()) {
                    System.err.println(" 404 ERROR found at: " + driver.getCurrentUrl());
                } else {
                    logger.info(" Page OK: " + driver.getCurrentUrl());
                }


                driver.close();
                driver.switchTo().window(mainWindow);
            } catch (Exception e) {
                logger.error("Exception while checking link: " + e.getMessage());
            }
        }

    }


    @Test
    public void ClickOnCourseButton_ShouldRedirectToExactPage() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");
        Thread.sleep(2000);

        WebElement clickOnCourses = driver.findElement(By.xpath("(//a[normalize-space(.)='B.Tech'])[3]"));
        clickOnCourses.click();

        Thread.sleep(3000);

        String expectedHeading = "B.Tech : Courses, Colleges, Eligibility, Admission, Specialisations, Syllabus";
        String expectedUrlPath = "/courses/b-tech/course-info"; // only path, not full URL

        WebElement heading = driver.findElement(
                By.xpath("//h1[@class='line-clamp-6 text-base font-medium leading-tight sm:text-lg sm:font-bold lg:text-3xl']")
        );
        String actualHeading = heading.getText();
        Assert.assertEquals(actualHeading, expectedHeading, "Page heading mismatch!");

        // Get current full URL
        String actualUrl = driver.getCurrentUrl();

        // Check if URL ends with the expected path
        Assert.assertTrue(
                actualUrl.endsWith(expectedUrlPath),
                "URL path mismatch! Expected path: " + expectedUrlPath + " but got: " + actualUrl
        );

        logger.info("Successfully redirected to correct course page.");
    }

    @Test
    public void ValidateAllthecourseFeesAndTotalcoursesvisible() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");
        Thread.sleep(2000);

        List<WebElement> validatecourses = driver.findElements(By.xpath("//div[@class=\"flex justify-between px-4 py-3 text-xs text-gray-500\"]"));

        for(WebElement course:validatecourses ) {
            logger.info(course.getText());
        }
    }

    @Test
    public void clickOncourses() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("window.scrollBy(0,1800);");
        Thread.sleep(2000);

        List<WebElement> button = driver.findElements(By.xpath("//h3[@class=\"w-full truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs\"]"));

        logger.info(button.size());

        for(int i=0;i<=button.size()-1;i++) {
            WebElement clickButton=button.get(i);
            clickButton.click();
            Thread.sleep(2000);

        }
    }
    public void slowClick(WebDriverWait wait, By locator, int delay) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
            Thread.sleep(delay); // slow natural delay
        } catch (Exception e) {
            // If animation/fade causes click issue, retry once
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        }
    }
}



