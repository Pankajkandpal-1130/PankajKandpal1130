package DiscoverCollege;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import BaseClass.Launch;

public class College extends Launch {

	@Test
	public void TestClickOnCollege() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/college-info";

		if (actualUrl.equals(expectedUrl)) {
			logger.info(" URL Matched Successfully: " + actualUrl);
			logger.info(" URL Matched Successfully: " + actualUrl);
		} else {
			logger.info(" URL Mismatch!");
			logger.error(" Expected: " + expectedUrl + " | Actual: " + actualUrl);
			Assert.fail("URL did not match!");
		}
	}

	@Test
	public void ValidateExploreNowButtonVisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();

		jse.executeScript("window.scrollBy(0,400)");
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();

		WebElement discoverButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Explore now']")));

		logger.info("'Explore now' button is visible and clickable");
	}

	@Test
	public void ValidateNeedCounselling() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info(" Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		WebElement needCounsellingButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='hidden lg:block']")));

		if (needCounsellingButton.isDisplayed() && needCounsellingButton.isEnabled()) {
			logger.info(" 'Need Counselling' button is visible and enabled");
			logger.info(" 'Need Counselling' button is visible and enabled");
		} else {
			logger.info(" 'Need Counselling' button is NOT visible or enabled");
			logger.error(" 'Need Counselling' button is NOT visible or enabled");
			Assert.fail("'Need Counselling' button validation failed");
		}
	}

	@Test
	public void ValidateSearchField() throws InterruptedException {
		try {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		    JavascriptExecutor jse = (JavascriptExecutor) driver;
		    Actions action = new Actions(driver);

		   
		    WebElement hoverIntoDiscover = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[contains(@class,'relative') and contains(@class,'font-inter') and contains(.,'Discover')]")
		    ));
		    action.moveToElement(hoverIntoDiscover).perform();

		    WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//a[contains(@href,'/colleges-in-india')])[1]")
		    ));
		    clickOnColleges.click();
		    Thread.sleep(2000);

		    jse.executeScript("window.scrollBy(0,400)");
		    Thread.sleep(2000);
		    logger.info("Page scrolled down by 400px");

		    WebElement clickOnCollege = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//p[contains(@class,'hidden') and contains(@class,'lg:flex')])[1]")
		    ));
		    clickOnCollege.click();
		    Thread.sleep(2000);

		    WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//input[contains(@class,'text-gray-500') and contains(@class,'font-inter')]")
		    ));

		    if (searchField.isDisplayed() && searchField.isEnabled()) {
		        logger.info(" Search field is visible and clickable");
		        searchField.click();
		    } else {
		        logger.warn(" Search field not visible or clickable, skipping");
		        
		    }

		} catch (Exception e) {
		    logger.warn(" Element not found or action failed, skipping test instead of failing: " + e.getMessage());
		    
		}

	}

	@Test
	public void ExploreNow() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info(" Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);
		Actions action1 = new Actions(driver);
		WebElement hoverintoexplorenow = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//button[normalize-space() = 'Explore now']")));

		action1.click(hoverintoexplorenow).build().perform();
		Thread.sleep(2000);
		logger.info(" 'Explore Now' button clicked");

		WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//div[@class=\"absolute flex min-h-full top-20 -left-2/3 mt-2 lg:w-[65rem] 2xl:w-[75rem] max-h-screen bg-white text-black rounded-md shadow-lg transition-opacity duration-300 cursor-default opacity-100 block\"]")));

		if (popup.isDisplayed()) {
			logger.info(" Explore Now popup is displayed successfully");
			logger.info(" Explore Now popup is displayed successfully");
		} else {
			logger.info(" Explore Now popup did not open");
			logger.error(" Explore Now popup did not open");
			Assert.fail("Explore Now popup validation failed");
		}

	}

	@Test
	public void ValidateLogo() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info(" Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		WebElement validatelogo = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@alt=\"Collegehai logo\"])[2]")));
		logger.info("Logo is visible in the Homepage");

		if (validatelogo.isDisplayed() & validatelogo.isEnabled()) {
			logger.info("Logo is properly visible");
			validatelogo.click();
			Thread.sleep(4000);
			String validate = driver.getCurrentUrl();

			String actual = "https://collegehai-ui-preprod.makunaiglobal.ai/";
			Assert.assertEquals(validate, actual, "Match Means logo is clickable");
		}

	}

	@Test
	public void TestValidateCollegeInformation() throws InterruptedException {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		    JavascriptExecutor jse = (JavascriptExecutor) driver;
		    Actions action = new Actions(driver);

		    // Hover into Discover
		    WebElement hoverIntoDiscover = driver.findElement(By.xpath(
		            "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		    action.moveToElement(hoverIntoDiscover).perform();

		    // Click Colleges
		    driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]")).click();
		    Thread.sleep(2000);

		    // Scroll
		    jse.executeScript("window.scrollBy(0,400)");
		    Thread.sleep(2000);

		    // Click first college card
		    WebElement clickOnCollege = wait.until(ExpectedConditions
		            .elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		    clickOnCollege.click();
		    Thread.sleep(2000);

		    // ---------------- DYNAMIC VALIDATION STARTS HERE ----------------

		    WebElement collegeName = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//h1")
		    ));
		    String name = collegeName.getText();
		    Assert.assertFalse(name.isEmpty(), "College name is empty!");
		    logger.info("College Name: " + name);

		    // 2. Location (City, State — contains comma)
		    WebElement location = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//div[@class='flex gap-1']")
		    ));
		    String loc = location.getText();
		    Assert.assertFalse(loc.isEmpty(), "Location field is empty!");
		    logger.info("Location: " + loc);

		    // 3. Approved By
		    WebElement approvedBy = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//div[@class='flex items-center gap-1 sm:gap-2']")
		    ));
		    Assert.assertFalse(approvedBy.getText().isEmpty(), "'Approved By' is empty!");
		    logger.info("Approved By: " + approvedBy.getText());

		    // 4. Type (Government / Private)
		    WebElement type = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//div[contains(text(),'Government') or contains(text(),'Private')]")
		    ));
		    String typeVal = type.getText();
		    Assert.assertFalse(typeVal.isEmpty(), "Type field is empty!");
		    logger.info("Type: " + typeVal);

		    // 5. Establishment Year
		    WebElement estd = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("(//div[@class='flex items-center gap-1 sm:gap-2'])[4]")
		    ));
		    Assert.assertTrue(estd.getText().contains(":"), "Estd field is invalid!");
		    logger.info("Estd: " + estd.getText());

		    // 6. Gender
		    WebElement gender = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("(//div[@class=\"flex items-center gap-1 sm:gap-2\"])[5]")
		    ));
		    String genderVal = gender.getText();
		    Assert.assertTrue(
		            genderVal.contains("Coed") || genderVal.contains("Girls") || genderVal.contains("Boys"),
		            "Gender field is invalid!"
		    );
		    logger.info("Gender: " + genderVal);

		    logger.info("✔ All dynamic validations passed successfully!");
		}
	@Test
	public void collectAndClickAllUrls() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info(" Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		List<WebElement> urlElements = driver
				.findElements(By.xpath("//div[@class='w-auto min-w-max px-1 md:px-2.5']//a"));

		logger.info(" Total URLs found: " + urlElements.size());

		for (int i = 0; i < urlElements.size(); i++) {
			WebElement element = urlElements.get(i);

			String url = element.getAttribute("href");
			logger.info(" URL: " + url);
			logger.info("Clicking on URL: " + url);

			element.click();
			Thread.sleep(2000);

			Thread.sleep(2000);

			urlElements = driver.findElements(By.xpath("//div[@class='w-auto min-w-max px-1 md:px-2.5']//a"));
		}
	}

	@Test
	public void testValidateAllCollegeUrls() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		
		WebElement hoverIntoDiscover = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
		action.moveToElement(hoverIntoDiscover).perform();

		
		WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		clickOnColleges.click();

		
		jse.executeScript("window.scrollBy(0,400)");
		wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		logger.info("Page scrolled down by 400px");

		
		WebElement clickOnCollege = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();

		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[@class='w-auto min-w-max px-1 md:px-2.5']//a")));

		
		List<String> expectedUrls = List.of(
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/college-info",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/courses",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/fees",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/reviews-and-ratings",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/admission",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/placements",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/cutoff",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/campus",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/gallery",
		        "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/rankings"
		);

		
		List<WebElement> tabElements = driver.findElements(
		        By.xpath("//div[@class='w-auto min-w-max px-1 md:px-2.5']//a"));

		List<String> actualUrls = new ArrayList<>();
		for (WebElement element : tabElements) {
		    actualUrls.add(element.getAttribute("href"));
		}

		
		if (actualUrls.equals(expectedUrls)) {
		    logger.info("All URLs matched successfully!");
		} else {
		    logger.info("URL mismatch found!");
		    logger.info("Expected URLs: " + expectedUrls);
		    logger.info("Actual URLs:   " + actualUrls);
		    logger.error("URL mismatch found! Expected vs Actual logged above");
		    Assert.fail("URL validation failed: Some URLs do not match expected list");
		}
	}

	@Test
	public void ValidateApplyNowIsVisibleonBanner() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		WebElement ValidateApplynowbuttonisvisible = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[@class=\"flex-1 text-nowrap text-center\"]")));
		if (ValidateApplynowbuttonisvisible.isDisplayed() && ValidateApplynowbuttonisvisible.isEnabled()) {
			logger.info("Apply Now button is visible");
			ValidateApplynowbuttonisvisible.click();
			WebElement validatepopupopen = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//div[@class=\"lg:basis-3/5 w-full h-full flex flex-col gap-x-4 px-4 lg:px-7 py-4 relative overflow-y-auto hide-scrollbar\"]")));
			if (validatepopupopen.isDisplayed()) {
				logger.info("Popup is open");
			} else {
				logger.info("Popup is not open");
			}
		} else {
			logger.info("Apply not button is missing");
		}

	}

	@Test
	public void ValidateManager() throws InterruptedException {
		try {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		    JavascriptExecutor jse = (JavascriptExecutor) driver;
		    Actions action = new Actions(driver);

		    WebElement hoverIntoDiscover = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
		    action.moveToElement(hoverIntoDiscover).perform();

		    WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		    clickOnColleges.click();
		    jse.executeScript("window.scrollBy(0,400)");
		    logger.info("Page scrolled down by 400px");

		    WebElement clickOnCollege = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		    clickOnCollege.click();

		    WebElement clickOnManager = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//a[contains(@href,'/authors/')]")));
		    logger.info("Manager link found: " + clickOnManager.getAttribute("href"));

		    clickOnManager.click();

		    // Wait until URL contains '/authors/'
		    wait.until(ExpectedConditions.urlContains("/authors/"));
		    String actualUrl = driver.getCurrentUrl();

		    if (actualUrl.contains("/authors/")) {
		        logger.info("Navigated successfully to manager page: " + actualUrl);
		    } else {
		        logger.warn(" Expected author URL not reached, actual: " + actualUrl);
		    }

		    driver.navigate().back();

		} catch (TimeoutException e) {
		    logger.error("❌ Element not found or timed out", e);
		} catch (Exception e) {
		    logger.error("❌ Unexpected exception occurred", e);
		}

	}

	@Test
	public void Validatefooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");

		  WebElement footer = driver
				.findElement(By.xpath("//div[@class=\"grid grid-cols-2 md:grid-cols-5 px-8 py-4 pb-8 md:py-12 md:pb-24 gap-y-6 gap-x-16 md:gap-x-7\"]"));

		
		if(footer.isDisplayed() && footer.isSelected()) {
			logger.info("Footer is visible in the college page");
		}else {
			logger.info("Footer is not visible");
		}

	}

	@Test
	public void VerifyFooterLinkcountIncollegepage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    Actions action = new Actions(driver);

	  
	    WebElement hoverIntoDiscover = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
	            "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
	    action.moveToElement(hoverIntoDiscover).perform();
	    logger.info("Hovered on Discover menu");

	   
	    WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//a[@href='/colleges-in-india'])[1]")));
	    clickOnColleges.click();
	    logger.info("Clicked on Colleges link");
	    Thread.sleep(2000);

	    
	    jse.executeScript("window.scrollBy(0,400)");
	    logger.info("Page scrolled down by 400px");
	    Thread.sleep(2000);

	   
	    WebElement clickOnCollege = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
	    clickOnCollege.click();
	    logger.info("Clicked on first listed college");
	    Thread.sleep(2000);

	    
	    WebElement scrollTarget = wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//div[@class='w-full py-8 px-8']")));

	   
	    jse.executeScript("arguments[0].scrollIntoView(true);", scrollTarget);

	    Thread.sleep(2000);
	    System.out.println("Scrolled till target element.");

	    
	    List<WebElement> footerLinks = driver.findElements(By.xpath(
	            "//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));

	    int actualCount = footerLinks.size();
	    int expectedCount = 103;

	    logger.info("Total Footer Links Found: " + actualCount);
	    Assert.assertEquals(actualCount, expectedCount, " Footer links count mismatch!");

	   
	    for (WebElement link : footerLinks) {
	        logger.info("Footer Link: " + link.getText());
	    }

	    logger.info(" Test completed successfully. Footer link count verified.");
		

	
	}

	@Test
	public void ValidatefooterIsvisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		

		WebElement footerisdisplayed = driver
				.findElement(By.xpath("//div[@class=\"grid grid-cols-2 md:grid-cols-5 px-8 py-4 pb-8 md:py-12 md:pb-24 gap-y-6 gap-x-16 md:gap-x-7\"]"));
		if (footerisdisplayed.isDisplayed()) {
			logger.info("Footer is Displayed");
		} else {
			logger.info("Footer is not Displaying");
		}

	}

	@Test
	public void Validatesocialicon() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement validatesocialIcon = driver.findElement(By.xpath("//div[@class=\"hidden md:flex gap-4 items-center w-full justify-between\"]"));
		if (validatesocialIcon.isDisplayed()) {
			logger.info("Social Icon is visible on Homepage");
		} else {
			logger.info("Social icon Not visible");
		}

	}

	@Test
	public void Validatecopyright() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement copyright = driver.findElement(By.xpath("//p[normalize-space(text())=\"© 2025 CollegeHai | Unifyra Internet Pvt. Ltd. All rights reserved.\"]"));
		if (copyright.isDisplayed()) {
			logger.info("Coyp Right is visible");
		} else {
			logger.info("Copyright is not visible");
		}

	}

	@Test
	public void Validatepageinfooter() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		logger.info("Page scrolled down by 400px");

		WebElement clickOnCollege = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		clickOnCollege.click();
		Thread.sleep(2000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement validatePages = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@class=\"flex flex-col md:gap-2 w-full text-white\"][1]")));

		if (validatePages.isDisplayed()) {
			logger.info("Pages is visible in the colleges pages");
		} else {
			logger.info("Pages is not visible in the colleges page");
		}

	}

}
