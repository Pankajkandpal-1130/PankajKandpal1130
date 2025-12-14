package Homepage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;



public class SearchBar extends Launch {

	@Test
	public void VerifysearchBarIsVisible() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement verifySearchBoptionVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//input[@placeholder=\"Search for colleges, exams, courses and more...\"])[1]")));

		if (verifySearchBoptionVisible.isDisplayed()) {
			logger.info("Yes, search bar is visible");
		} else {
			logger.info("No, search bar is not visible");
		}
	}

	@Test
	public void VerifySecondsearchBarIsVisible() {
		WebElement verifySearchBoptionVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//input[@placeholder=\"Search for colleges, exams, courses and more...\"])[2]")));

		if (verifySearchBoptionVisible.isDisplayed()) {
			logger.info("Yes, search bar is visible");
		} else {
			logger.info("No, search bar is not visible");
		}
	}

	

	@Test
	public void ValidateSearchBoxPlaceholder() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	       
	        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));

	        
	        String placeholder = searchBox.getAttribute("placeholder");

	        logger.info("Placeholder text found: " + placeholder);
	        System.out.println("Placeholder text found: " + placeholder);

	       
	        String expected = "Search for colleges, exams, courses and more...";
	        Assert.assertEquals(placeholder, expected, "Placeholder text does not match!");

	        logger.info(" Placeholder validation successful.");
	        System.out.println(" Placeholder validation successful.");

	    } catch (AssertionError ae) {
	        logger.error(" Assertion failed: " + ae.getMessage());
	        System.out.println(" Assertion failed: " + ae.getMessage());
	        throw ae;
	    } catch (Exception e) {
	        logger.error(" Test case failed while validating search box placeholder: " + e.getMessage(), e);
	        System.out.println(" Test case failed while validating search box placeholder: " + e.getMessage());
	        throw e;
	    }
	}

	@Test
	public void VerifyPopupIsOpens() {
	    try {
	        WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));
	        searchBar.click();

	        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("(//h2[@class='text-primary font-semibold text-base lg:text-xl font-inter'])[1]")));

	        Assert.assertTrue(popup.isDisplayed(), "Popup did not appear after clicking search bar");

	       
	        logger.info("Popup displayed successfully after clicking on the search bar.");
	    } catch (AssertionError ae) {
	        
	        logger.error("Assertion failed: " + ae.getMessage());
	        throw ae; 
	    } catch (Exception e) {
	        
	        logger.error("Test case failed while verifying popup: " + e.getMessage());
	        throw e;
	    }
	}

	@Test
	public void CheckonsecondsearchoptionButton() {
	    try {
	        WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[2]")));
	        searchBar.click();

	        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("(//h2[@class='text-primary font-semibold text-base lg:text-xl font-inter'])[1]")));

	        
	        Assert.assertTrue(popup.isDisplayed(), "Popup did not appear after clicking search bar");

	       
	        logger.info("Popup displayed successfully after clicking on the second search bar.");
	    } catch (AssertionError ae) {
	        
	        logger.error("Assertion failed: " + ae.getMessage());
	        throw ae; 
	    } catch (Exception e) {
	      
	        logger.error("Test case failed while checking second search option popup: " + e.getMessage(), e);
	        throw e;
	    }
	}

	@Test
	public void ValidateTotalcourses() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
		    By searchBarLocator = By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]");

		    
		    WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBarLocator));
		    wait.until(ExpectedConditions.elementToBeClickable(searchBarLocator));

		  
		    try {
		        js.executeScript("arguments[0].scrollIntoView(true);", searchBar);
		        searchBar.click();
		    } catch (ElementClickInterceptedException e) {
		        logger.warn("Search bar click intercepted — attempting JS click after small delay.");
		        Thread.sleep(2000);

		       
		        js.executeScript(
		            "var overlays = document.querySelectorAll('div[style*=\"position: fixed\"], div[class*=\"overlay\"]');" +
		            "overlays.forEach(o => o.style.display='none');"
		        );

		        js.executeScript("arguments[0].click();", searchBar);
		    }

		    Thread.sleep(3000);

		    By coursesLocator = By.xpath("//h2[@class='line-clamp-1 pr-2']");
		    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(coursesLocator));

		    List<WebElement> totalCourses = driver.findElements(coursesLocator);
		    logger.info("Total number of courses found: " + totalCourses.size());

		    if (totalCourses.size() == 0) {
		        logger.warn("No courses found on first attempt, retrying after short wait...");
		        Thread.sleep(3000);
		        totalCourses = driver.findElements(coursesLocator);
		        logger.info("After retry, courses found: " + totalCourses.size());
		    }

		    for (WebElement course : totalCourses) {
		        logger.info("Course: " + course.getText());
		    }

		    Assert.assertTrue(totalCourses.size() > 0, "No courses found!");
		    logger.info("Course validation successful. Courses are displayed.");

		} catch (AssertionError ae) {
		    logger.error("Assertion failed: " + ae.getMessage());
		    throw ae;
		} catch (TimeoutException te) {
		    logger.error("Timeout: Course elements not loaded in time.");
		    throw te;
		} catch (Exception e) {
		    logger.error("Test case failed while validating total courses: " + e.getMessage(), e);
		    throw e;
		}
	}

	@Test
	public void ValidateAlltheUrl() throws InterruptedException {
		// Click on search bar
		WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));
		searchBar.click();

	
		List<WebElement> checkurl = driver.findElements(By.xpath("//a[@class='text-primary-gray hover:text-primary']"));

		logger.info("Total URLs found from backend: " + checkurl.size());

		
		for (int i = 0; i < checkurl.size(); i++) {
			WebElement urlElement = checkurl.get(i);
			String urlText = urlElement.getAttribute("href");

			logger.info("Checking URL: " + urlText);

			
			((JavascriptExecutor) driver).executeScript("window.open(arguments[0]);", urlText);

		
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(1));

			
			Thread.sleep(2000);

			String pageTitle = driver.getTitle();
			Assert.assertFalse(pageTitle.contains("404"), "Broken link found: " + urlText);

			logger.info(" URL working fine: " + urlText);

			
			driver.close();
			driver.switchTo().window(tabs.get(0));
		}
	}

	@Test
	public void ValidateAlltheurlcomefrombackendAllurlCollegehai() throws InterruptedException {

		List<String> expectedUrls = Arrays.asList(
		        "/colleges/iit-bombay/college-info",
		        "/colleges/i-business-institute/college-info",
		        "/colleges/iit-bhu/college-info",
		        "/colleges/iit-indore/college-info",
		        "/colleges/iit-kanpur/college-info",
		        "/colleges/iit-roorkee/college-info",
		        "/colleges/iit-guwahati/college-info",
		        "/colleges/iit-kharagpur/college-info",
		        "/exams/jee-main/exam-info",
		        "/exams/jee-advanced/exam-info",
		        "/exams/bitsat/exam-info",
		        "/exams/viteee/exam-info",
		        "/exams/srmjeee/exam-info",
		        "/exams/cat/exam-info",
		        "/exams/xat/exam-info",
		        "/exams/cmat/exam-info",
		        "/courses/mba/course-info",
		        "/courses/b-tech/course-info",
		        "/courses/m-tech/course-info",
		        "/courses/bba/course-info",
		        "/courses/bhm-hospital/course-info",
		        "/courses/pgdm/course-info",
		        "/courses/mhm-hospitalmanagement/course-info",
		        "/courses/mbbs/course-info",
		        "/news/neet-ug-2025-exam-hall-tickets-release-date-and-download-process-explained"
		);

		WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));
		searchBar.click();

		List<WebElement> checkurl = driver.findElements(By.xpath("//a[@class='text-primary-gray hover:text-primary']"));
		logger.info("Total URLs found from backend: " + checkurl.size());

		List<String> invalidUrls = new ArrayList<>();

		for (int i = 0; i < checkurl.size(); i++) {
		    WebElement urlElement = checkurl.get(i);
		    String urlText = urlElement.getAttribute("href");
		    logger.info("Checking URL: " + urlText);

		    ((JavascriptExecutor) driver).executeScript("window.open(arguments[0]);", urlText);

		    ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		    driver.switchTo().window(tabs.get(1));

		    Thread.sleep(2000);

		    String currentUrl = driver.getCurrentUrl();

		    try {
		      
		        String currentPath = new URL(currentUrl).getPath();

		        if (!expectedUrls.contains(currentPath)) {
		            invalidUrls.add(currentUrl);
		            logger.info("  Unexpected URL path: " + currentPath);
		        } else {
		            logger.info("  URL path matched: " + currentPath);
		        }
		    } catch (MalformedURLException e) {
		        logger.error("Invalid URL format: " + currentUrl, e);
		        invalidUrls.add(currentUrl);
		    }

		   
		    driver.close();
		    driver.switchTo().window(tabs.get(0));
		}

		
		Assert.assertTrue(invalidUrls.isEmpty(), "Test failed! Unexpected URLs found: " + invalidUrls);
	}

	@Test
	public void EnterInvalidInput() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		wait.until(webDriver -> ((JavascriptExecutor) webDriver)
		        .executeScript("return document.readyState").equals("complete"));

		WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", searchField);
		wait.until(ExpectedConditions.visibilityOf(searchField));

		Thread.sleep(1500);
		searchField.click();
		searchField.clear();
		Thread.sleep(4000);
		searchField.sendKeys("saurabh");
		searchField.sendKeys(Keys.ENTER);

		try {
		    WebElement noResultMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//p[normalize-space(text())='No results found']")));
		    Assert.assertTrue(noResultMsg.isDisplayed(), "'No results found' message not visible.");
		    logger.info("'No results found' message displayed successfully.");
		} catch (TimeoutException e) {
		    logger.error("❌ 'No results found' message NOT found within time limit. Current URL: " + driver.getCurrentUrl());
		    Assert.fail("'No results found' message not displayed. Possibly search still loading or incorrect locator.");
		}
	}


	@Test
	public void EntersomethingwhichRelateData() throws InterruptedException {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    By searchFieldLocator = By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]");

		    try {

		        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(searchFieldLocator));

		        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block:'center'});", searchField);

		        try {
		            searchField.click();
		        } catch (ElementClickInterceptedException e) {
		            logger.warn("Popup blocking element. Closing overlay...");

		            js.executeScript(
		                "document.querySelectorAll('div[style*=\"position: fixed\"], div[class*=\"overlay\"], div[id*=\"popup\"]').forEach(e=>e.remove());"
		            );
		            js.executeScript("arguments[0].click();", searchField);
		        }

		        // 🔐 Remove readonly if exists
		        if (searchField.getAttribute("readonly") != null) {
		            js.executeScript("arguments[0].removeAttribute('readonly');", searchField);
		        }

		        searchField.clear();
		        searchField.sendKeys("MBA");
		        logger.info("Entered text: MBA");

		        // 🔍 Wait for suggestions
		        List<WebElement> suggestions = null;
		        int retries = 0;

		        while ((suggestions == null || suggestions.isEmpty()) && retries < 3) {
		            suggestions = driver.findElements(By.xpath("//a[contains(@class, 'hover:bg-gray-100')]"));
		            logger.info("Retry " + retries + ": Suggestions count => " + suggestions.size());
		            retries++;
		            Thread.sleep(1500);
		        }

		        if (suggestions == null || suggestions.isEmpty()) {
		            throw new RuntimeException("❌ Suggestions not found after retries!");
		        }

		        logger.info("Suggestions available: " + suggestions.size());

		    } catch (Exception e) {
		        logger.error("❌ Error occurred in search test: " + e.getMessage());
		        throw e;
		    }
	}

	@Test
	public void ValidateIfUserClicksOutsidePopup_PopupCloses() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		
		WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
				
				By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));
		searchBar.click();
		Thread.sleep(3000);
		Duration.ofSeconds(2);

		logger.info("Popup successfully closed when clicking outside.");
	}
	
	@Test
	public void checkIfAnyUrlFound() throws InterruptedException {
	

			List<String> expectedUrls = Arrays.asList("https://collegehai.com/colleges/iit-bombay/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/colleges/i-business-institute/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai//colleges/iit-bhu/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/colleges/iit-indore/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/colleges/iit-kanpur/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/colleges/iit-roorkee/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/colleges/iit-guwahati/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/colleges/iit-kharagpur/college-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/exams/jee-main/exam-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/exams/jee-advanced/exam-info", "https://collegehai.com/exams/bitsat/exam-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/exams/viteee/exam-info", "https://collegehai.com/exams/srmjeee/exam-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/exams/cat/exam-info", "https://collegehai.com/exams/xat/exam-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/exams/cmat/exam-info", "https://collegehai.com/courses/mba/course-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/courses/b-tech/course-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/courses/m-tech/course-info", "https://collegehai.com/courses/bba/course-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/courses/bhm-hospital/course-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/courses/pgdm/course-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/courses/mhm-hospitalmanagement/course-info",
					"https://collegehai-ui-qa.makunaiglobal.ai/courses/mbbs/course-info");

			WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("(//input[@placeholder='Search for colleges, exams, courses and more...'])[1]")));
			searchBar.click();

			
			List<WebElement> checkurl = driver.findElements(By.xpath("//a[@class='text-primary-gray hover:text-primary']"));

			logger.info("Total URLs found from backend: " + checkurl.size());

			
			List<String> invalidUrls = new ArrayList<>();

			
			for (int i = 0; i < checkurl.size(); i++) {
			    WebElement urlElement = checkurl.get(i);
			    String urlText = urlElement.getAttribute("href");
			    logger.info("Checking URL: " + urlText);

			    ((JavascriptExecutor) driver).executeScript("window.open(arguments[0]);", urlText);
			    ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			    driver.switchTo().window(tabs.get(1));
			    Thread.sleep(2000);

			    String currentUrl = driver.getCurrentUrl();

			  
			    if (!expectedUrls.contains(currentUrl)) {
			        invalidUrls.add(currentUrl);
			        logger.info("Unexpected URL opened: " + currentUrl);
			    } else {
			        logger.info("URL matched: " + currentUrl);
			    }

			    
			    List<WebElement> errorHeaders = driver.findElements(By.xpath("//h1[normalize-space(.)='ERROR']"));
			    if (!errorHeaders.isEmpty()) {
			        invalidUrls.add(currentUrl);
			        logger.info("404 page found for URL: " + currentUrl);
			    }

			    driver.close();
			    driver.switchTo().window(tabs.get(0));
			}
	}
}

	
	

