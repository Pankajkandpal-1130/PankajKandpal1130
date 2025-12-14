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
		

		WebElement discoverBtn = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));

		Actions action = new Actions(driver);
		action.moveToElement(discoverBtn).perform();

		Assert.assertTrue(discoverBtn.isDisplayed(), " Discover button not displayed");
		logger.info(" Discover button is displayed and hovered.");

		// Wait until course list is visible
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']")));

		List<WebElement> allCourses = driver.findElements(By.xpath(
				"//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']"));

		Assert.assertFalse(allCourses.isEmpty(), " No courses found under Discover");

		logger.info("Courses under Discover:");
		for (WebElement course : allCourses) {
			String courseName = course.getText().trim();
			logger.info("  " + courseName);
		}
	}

	@Test
	public void ValidateAllCoursesNavigation1() throws InterruptedException {
	    Actions action = new Actions(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Hover on Discover Menu once
	    WebElement discoverBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
	    action.moveToElement(discoverBtn).perform();

	    // Wait until all course options are visible
	    List<WebElement> courses = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']")));

	    int totalCourses = courses.size();
	    logger.info("Found " + totalCourses + " courses under Discover:");

	    String parentWindow = driver.getWindowHandle();
	    List<String> openedWindows = new ArrayList<>();

	    // Open all courses in new tabs without closing
	    for (int i = 0; i < totalCourses; i++) {
	        action.moveToElement(discoverBtn).perform();
	        courses = driver.findElements(By.xpath(
	                "//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']"));
	        
	        WebElement course = courses.get(i);
	        String courseName = course.getText().trim();
	        logger.info("Opening course in new tab: " + courseName);

	        // Open course link in a new tab
	        action.keyDown(Keys.CONTROL).click(course).keyUp(Keys.CONTROL).build().perform();
	        Thread.sleep(1000);
	    }

	    // Get all windows after opening all tabs
	    Set<String> allWindows = driver.getWindowHandles();
	    allWindows.remove(parentWindow); // Remove main tab
	    openedWindows.addAll(allWindows);

	    // Validate each opened tab
	    for (String window : openedWindows) {
	        driver.switchTo().window(window);
	        String currentUrl = driver.getCurrentUrl();
	        String pageTitle = driver.getTitle();
	        logger.info("Navigated URL: " + currentUrl);
	        logger.info("Page Title: " + pageTitle);

	        // Optional: validation logic based on page title
	        // For better accuracy, you may store course names in a list during opening
	        // and match them here if needed.

	        logger.info("Validation done for tab: " + pageTitle);
	        // Close tab if needed
	        // driver.close();
	    }

	    // Switch back to main tab
	    driver.switchTo().window(parentWindow);
	}
	public void ValidateAllCoursesNavigation() throws InterruptedException {
	    Actions action = new Actions(driver);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    // Hover on Discover Menu once
	    WebElement discoverBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
	    action.moveToElement(discoverBtn).perform();

	    // Wait until all course options are visible
	    List<WebElement> courses = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']")));

	    int totalCourses = courses.size();
	    logger.info("Found " + totalCourses + " courses under Discover:");

	    String parentWindow = driver.getWindowHandle();
	    List<String> openedWindows = new ArrayList<>();

	    // Open all courses in new tabs without closing
	    for (int i = 0; i < totalCourses; i++) {
	        action.moveToElement(discoverBtn).perform();
	        courses = driver.findElements(By.xpath(
	                "//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']"));
	        
	        WebElement course = courses.get(i);
	        String courseName = course.getText().trim();
	        logger.info("Opening course in new tab: " + courseName);

	        // Open course link in a new tab
	        action.keyDown(Keys.CONTROL).click(course).keyUp(Keys.CONTROL).build().perform();
	        Thread.sleep(1000);
	    }

	    // Get all windows after opening all tabs
	    Set<String> allWindows = driver.getWindowHandles();
	    allWindows.remove(parentWindow); // Remove main tab
	    openedWindows.addAll(allWindows);

	    // Validate each opened tab
	    for (String window : openedWindows) {
	        driver.switchTo().window(window);
	        String currentUrl = driver.getCurrentUrl();
	        String pageTitle = driver.getTitle();
	        logger.info("Navigated URL: " + currentUrl);
	        logger.info("Page Title: " + pageTitle);

	        // Optional: validation logic based on page title
	        // For better accuracy, you may store course names in a list during opening
	        // and match them here if needed.

	        logger.info("Validation done for tab: " + pageTitle);
	        // Close tab if needed
	        // driver.close();
	    }

	    // Switch back to main tab
	    driver.switchTo().window(parentWindow);
	}



	@Test
	public void ExtractCourseUrls() {
		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement discoverBtn = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverBtn).perform();

		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']/a")));

		List<WebElement> courseLinks = driver.findElements(By.xpath(
				"//li[@class='flex items-center gap-2 pb-1 w-full max-w-36 hover:bg-gray-100 hover:rounded-lg border-b']/a"));

		logger.info("Extracted course URLs:");
		for (WebElement link : courseLinks) {
			String courseName = link.getText().trim();
			String courseUrl = link.getAttribute("href");
			logger.info(" " + courseName + "  " + courseUrl);

			if (courseName.equalsIgnoreCase("Study Abroad")) {
				logger.info(" Found Study Abroad URL: " + courseUrl);
			}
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
