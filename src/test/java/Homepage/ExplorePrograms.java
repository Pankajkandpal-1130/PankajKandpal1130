package Homepage;

import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class ExplorePrograms extends Launch {

	@Test
	public void ValidateExploreProgramTab() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0, 700);");
		Thread.sleep(2000);
		WebElement validatetextisvisible = driver
				.findElement(By.xpath("//h2[normalize-space(.)=\"Explore Programs\"]"));
		logger.info("The logger message is visible :" + validatetextisvisible.getText());

	}

	@Test
	public void ValidateLeftAndRightButton() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0, 700);");
		Thread.sleep(2000);
		for (int i = 0; i <= 3; i++) {
			driver.findElement(By.xpath("(//img[@alt='right-arrow'])[19]")).click();
			Thread.sleep(2000);
		}
		for (int j = 0; j <= 3; j++) {
			driver.findElement(By.xpath("(//img[contains(@alt,'left-arrow')])[3]")).click();
		}
	}

	@Test
	public void PrintAllthecourses() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0, 700);");
		Thread.sleep(2000);
		List<WebElement> printAllcoursesName = driver.findElements(By.xpath(
				"//p[contains(@class,'w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs')]"));
		for (WebElement courses : printAllcoursesName) {
			logger.info("The courses name :" + courses.getText());
		}

	}

	@Test
	public void ClickAllCoursesOneByOne() throws InterruptedException {
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Scroll down to load courses
	    jse.executeScript("window.scrollBy(0, 700);");
	    Thread.sleep(2000);

	    // Find all course elements
	    List<WebElement> allCourses = driver.findElements(By.xpath(
	        "//p[contains(@class,'w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs')]"
	    ));

	    logger.info("Total courses found: " + allCourses.size());

	    for (int i = 0; i < allCourses.size(); i++) {
	        WebElement course = allCourses.get(i);
	        String courseName = course.getText();
	        logger.info("Clicking on course: " + courseName);

	        try {
	            // Wait until clickable and scroll into view
	            wait.until(ExpectedConditions.elementToBeClickable(course));
	            jse.executeScript("arguments[0].scrollIntoView(true);", course);

	            // Click the course using JS click to avoid interception
	            jse.executeScript("arguments[0].click();", course);
	            Thread.sleep(2000);

	            // Handle potential popup dynamically
	            List<WebElement> popup = driver.findElements(By.xpath("//div[contains(@class,'popup-class')]")); // replace with actual popup locator
	            if (!popup.isEmpty()) {
	                logger.info("Popup detected, closing...");
	                WebElement closeBtn = driver.findElement(By.xpath("//button[contains(@class,'close-btn')]")); // replace with actual close button
	                wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
	                closeBtn.click();
	                Thread.sleep(1000); // wait after closing
	            }

	        } catch (ElementClickInterceptedException e) {
	            logger.warn("Click intercepted, retrying with JS click: " + courseName);
	            jse.executeScript("arguments[0].scrollIntoView(true);", course);
	            Thread.sleep(500);
	            jse.executeScript("arguments[0].click();", course);
	        } catch (Exception e) {
	            logger.error("Error clicking course: " + courseName + " | " + e.getMessage());
	        }
	    }

	    logger.info("All courses clicked successfully.");
	}	
	@Test
	public void ValidateAlltheUrlcorrect() throws InterruptedException {
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    jse.executeScript("window.scrollBy(0, 700);");
	    Thread.sleep(2000);

	    // Collect all courses
	    List<WebElement> allCourses = driver.findElements(By.xpath(
	        "//p[contains(@class,'w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs')]"
	    ));
	    logger.info("Total courses found: " + allCourses.size());

	    for (int i = 0; i < allCourses.size(); i++) {
	        // Re-find to avoid StaleElementReferenceException
	        allCourses = driver.findElements(By.xpath(
	            "//p[contains(@class,'w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs')]"
	        ));

	        WebElement course = allCourses.get(i);
	        String courseName = course.getText().trim();
	        logger.info("\n=== Clicking on course: " + courseName + " ===");

	        course.click();
	        Thread.sleep(2000);

	        // Collect all URLs inside this course section
	        List<WebElement> collectAlltheUrl = driver.findElements(By.xpath(
	            "//a[@class='mt-3 flex items-center justify-between border-t px-4 py-2']"
	        ));
	        logger.info("Total URLs found: " + collectAlltheUrl.size());

	        for (int j = 0; j < collectAlltheUrl.size(); j++) {
	            WebElement collectUrl = collectAlltheUrl.get(j);
	            String url = collectUrl.getAttribute("href");

	            if (url != null && !url.isEmpty()) {
	                logger.info("URL " + (j + 1) + ": " + url);
	            } else {
	                logger.info("URL " + (j + 1) + ": [No href found]");
	            }
	        }
	    }
	}
	
	
	@Test
	public void validateCourseUrls() throws InterruptedException {
	    JavascriptExecutor jse = (JavascriptExecutor) driver;

	    // Scroll to courses section
	    jse.executeScript("window.scrollBy(0, 700);");
	    Thread.sleep(2000);

	    // Define expected URLs per course (absolute URLs)
	    Map<String, List<String>> expectedUrls = new HashMap<>();
	    expectedUrls.put("B.Tech", Arrays.asList(
	            "https://collegehai.com/b-tech-colleges-in-india",
	            "https://collegehai.com/exams/engineering",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("MBA", Arrays.asList(
	            "https://collegehai.com/mba-colleges-in-india",
	            "https://collegehai.com/exams/management",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("M.Tech.", Arrays.asList(
	            "https://collegehai.com/m-tech-colleges-in-india",
	            "https://collegehai.com/exams/engineering",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("BBA", Arrays.asList(
	            "https://collegehai.com/bba-colleges-in-india",
	            "https://collegehai.com/exams/management",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("PGDM", Arrays.asList(
	            "https://collegehai.com/pgdm-colleges-in-india",
	            "https://collegehai.com/exams/management",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("MBBS", Arrays.asList(
	            "https://collegehai.com/mbbs-colleges-in-india",
	            "https://collegehai.com/exams/medical",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("BPT", Arrays.asList(
	            "https://collegehai.com/bpt-colleges-in-india",
	            "https://collegehai.com/exams/medical",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("BAMS", Arrays.asList(
	            "https://collegehai.com/bams-colleges-in-india",
	            "https://collegehai.com/exams/medical",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("BHMS", Arrays.asList(
	            "https://collegehai.com/bhms-colleges-in-india",
	            "https://collegehai.com/exams/medical",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("MD", Arrays.asList(
	            "https://collegehai.com/md-colleges-in-india",
	            "https://collegehai.com/exams/medical",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("B.Sc", Arrays.asList(
	            "https://collegehai.com/b-sc-colleges-in-india",
	            "https://collegehai.com/exams/science",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("M.Sc", Arrays.asList(
	            "https://collegehai.com/m-sc-colleges-in-india",
	            "https://collegehai.com/exams/science",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("BA LLB / BBA LLB", Arrays.asList(
	            "https://collegehai.com/ba-llb-bba-llb-colleges-in-india",
	            "https://collegehai.com/exams/law",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("LLM", Arrays.asList(
	            "https://collegehai.com/llm-colleges-in-india",
	            "https://collegehai.com/exams/law",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("B.Pharm", Arrays.asList(
	            "https://collegehai.com/b-pharm-colleges-in-india",
	            "https://collegehai.com/exams/pharmacy",
	            "https://collegehai.com/study-abroad"));
	    expectedUrls.put("D.Pharm", Arrays.asList(
	            "https://collegehai.com/d-pharm-colleges-in-india",
	            "https://collegehai.com/exams/pharmacy",
	            "https://collegehai.com/study-abroad"));

	    // Collect all course elements
	    List<WebElement> allCourses = driver.findElements(By.xpath(
	            "//p[contains(@class,'w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs')]"
	    ));

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    for (int i = 0; i < allCourses.size(); i++) {
	        // Re-fetch elements to avoid StaleElementReferenceException
	        allCourses = driver.findElements(By.xpath(
	                "//p[contains(@class,'w-full self-center truncate text-center font-sans text-xxs leading-tight tracking-tight lg:text-xs')]"
	        ));

	        WebElement course = allCourses.get(i);
	        String courseName = course.getText().trim();

	        logger.info("\n=== Validating URLs for course: " + courseName + " ===");

	        try {
	            // Click on the course safely
	            wait.until(ExpectedConditions.elementToBeClickable(course)).click();
	        } catch (ElementClickInterceptedException e) {
	            logger.warn("Click intercepted, trying JS click for course: " + courseName);
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", course);
	        }

	        // Wait for URL links to appear
	        List<WebElement> collectAlltheUrl = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	                By.xpath("//a[@class='mt-3 flex items-center justify-between border-t px-4 py-2']")
	        ));

	        // Get actual URLs as absolute URLs
	        List<String> actualUrls = new ArrayList<>();
	        for (WebElement e : collectAlltheUrl) {
	            String href = e.getAttribute("href");
	            if (href != null && !href.isEmpty()) {
	                actualUrls.add(href.trim());
	            }
	        }

	        // Fetch expected URLs
	        List<String> expected = expectedUrls.get(courseName);
	        Assert.assertNotNull(expected, "No expected URLs mapped for course: " + courseName);

	        // Compare URLs
	        Assert.assertEquals(actualUrls, expected, "URLs mismatch for course: " + courseName);
	        logger.info("Validation passed for course: " + courseName);

	        // Navigate back to main courses page
	        driver.navigate().back();
	        Thread.sleep(2000);
	    }

	    logger.info("=== All course URL validations completed ===");
	
	
}
}

	       
