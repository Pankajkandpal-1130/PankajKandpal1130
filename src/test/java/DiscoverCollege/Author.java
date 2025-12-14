package DiscoverCollege;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;
import Utils.PopupHandler;



public class Author extends Launch {

	@Test
	public void ValidateAuthor() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		
		WebElement hoverIntoDiscover = wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[contains(@class,'relative') and contains(@class,'font-inter') and contains(.,'Discover')]")
		));
		action.moveToElement(hoverIntoDiscover).perform();
		logger.info("Hovered on Discover menu.");

		
		WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("(//a[contains(@href,'/colleges-in-india')])[1]")
		));
		clickOnColleges.click();
		logger.info("Clicked on 'Colleges in India'.");
		Thread.sleep(2000);

		
		jse.executeScript("window.scrollBy(0, 400)");
		Thread.sleep(1000);
		logger.info("Page scrolled down by 400px.");

		
		WebElement clickOnCollege = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("(//p[contains(@class,'hidden') and contains(@class,'lg:flex')])[1]")
		));
		clickOnCollege.click();
		logger.info("Clicked first college card.");
		Thread.sleep(2000);

		
		WebElement clickOnManager = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//a[contains(@href,'/authors/') and contains(@class,'text-blue-600')]")
		));

		if (clickOnManager.isDisplayed()) {
		    logger.info("Manager Name is displayed.");
		}

	
		clickOnManager.click();
		logger.info("Clicked on Manager link.");
		Thread.sleep(4000);

		
		String actualUrl = driver.getCurrentUrl();

		// Expected URL pattern (dynamic)
		String urlPattern = "https://collegehai-ui-preprod\\.makunaiglobal\\.ai/authors/[a-zA-Z0-9_-]+";

		if (actualUrl.matches(urlPattern)) {
		    logger.info(" URL structure is valid: " + actualUrl);
		} else {
		    logger.error(" Invalid URL format: " + actualUrl);
		}

		Assert.assertTrue(actualUrl.matches(urlPattern), "URL format validation failed");
	}

	@Test
	public void ValidateAuthodfieldIsvisible() throws InterruptedException {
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

		WebElement validateManagerisvisible = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//div[@class=\"my-1 flex flex-col gap-2 text-xs text-primary-text\"]")));
		boolean isVisible = validateManagerisvisible.isDisplayed();
		if (isVisible) {
			logger.info("Manager Name field is visible.");
		} else {
			logger.error(" Manager Name field is NOT visible.");
		}

		Assert.assertTrue(isVisible, "Manager Name field should be visible on the page.");
	}

	@Test
	public void ClickoncollegeInsideAuthor() throws InterruptedException {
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

		// 6️⃣ Wait for Manager link to be visible and clickable
		WebElement clickOnManager = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//a[contains(@class,'text-blue-600') and contains(@class,'hover:underline')]")));

		jse.executeScript("arguments[0].scrollIntoView({block: 'center'});", clickOnManager);
		Thread.sleep(1000);

		try {
			clickOnManager.click();
			logger.info(" Clicked on Manager link normally.");
		} catch (Exception e) {
			logger.warn(" Normal click failed, using JavaScript click. Reason: " + e.getMessage());
			jse.executeScript("arguments[0].click();", clickOnManager);
		}

		Thread.sleep(4000);
		logger.info("Manager profile page opened successfully.");

	}

	@Test
	public void ClickonthecollegeInsideAuthorpage() throws InterruptedException {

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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class='truncate whitespace-nowrap text-base text-blue-600 hover:underline']")));
		Thread.sleep(3000);
		PopupHandler.closePopup(driver); // ensure no popup again

		List<WebElement> colleges = driver.findElements(
		        By.xpath("//a[contains(@href,'college') and normalize-space(text())!='']")
		);

		if (!colleges.isEmpty()) {

		    WebElement college = colleges.get(0);

		    // Scroll into view fully
		    jse.executeScript("arguments[0].scrollIntoView({block:'center'});", college);
		    Thread.sleep(1000);

		    try {
		        wait.until(ExpectedConditions.elementToBeClickable(college)).click();
		        logger.info("Clicked college normally: " + college.getText());
		    } catch (Exception e) {
		        logger.warn("⚠ Normal click failed → applying JavaScript click");

		        jse.executeScript("arguments[0].click();", college);
		        logger.info("✔ Clicked college using JS: " + college.getText());
		    }

		} else {
		    logger.error("❌ No college link found!");
		    Assert.fail("College list not found — Test Aborted.");
		}
	}
	@Test
	public void validateSocialLink() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);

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
	public void ValidatePagesinFooter() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);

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

	@Test
	public void ValidateCopyrightInfooter() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);

		long lastHeight = (long) jse.executeScript("return document.body.scrollHeight;");
	    while (true) {
	        jse.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	        Thread.sleep(1500);
	        long newHeight = (long) jse.executeScript("return document.body.scrollHeight;");
	        if (newHeight == lastHeight) {
	            break; // reached bottom
	        }
	        lastHeight = newHeight;
	    }
	    logger.info("Scrolled to the bottom of the page");

	    // Validate that the copyright section is visible
	    WebElement copyright = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//p[normalize-space(text())=\"© 2025 CollegeHai | Unifyra Internet Pvt. Ltd. All rights reserved.\"]")));

	    Assert.assertTrue(copyright.isDisplayed(), " Copyright not visible at the bottom!");
	    logger.info(" Copyright is visible");

	    logger.info("Test completed successfully: Manager navigation and full-page scroll verified.");
	
	}

	@Test
	public void ValidatefooterIsVisible() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement footerisdisplayed = driver
				.findElement(By.xpath("//div[@class='grid grid-cols-2 md:grid-cols-5 px-8 py-4 pb-8 md:py-12 md:pb-24 gap-y-6 gap-x-16 md:gap-x-7']"));
		if (footerisdisplayed.isDisplayed()) {
			logger.info("Footer is Displayed");
		} else {
			logger.info("Footer is not Displaying");
		}

	}

	@Test
	public void VerifyFootercountlink() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);
		WebElement targetElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[@class='font-semibold text-lg leading-[163%] mb-1 text-[#334988]']")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", targetElement);
		logger.info("Scrolled till the target element: " + targetElement.getText());

		Thread.sleep(3000);

		// (Optional) Verify element visibility or take further actions
		if (targetElement.isDisplayed()) {
		    logger.info("Target section is visible on screen.");
		} else {
		    logger.warn("Target section is not visible.");
		}

		// Continue with footer links logic
		List<WebElement> footerLinks = driver.findElements(By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));

		logger.info("Total footer links found: " + footerLinks.size());
		Assert.assertTrue(footerLinks.size() > 0, "No footer links found!");

		for (WebElement link : footerLinks) {
		    logger.info("Footer Link Text: " + link.getText());
		}
	}

	@Test
	public void ValidateExploreButton() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);

		hoverIntoDiscover = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-black\"]")));

		if (hoverIntoDiscover.isDisplayed() && hoverIntoDiscover.isEnabled()) {
			logger.info("Button is visible");
		} else {
			logger.info("Discover button is not visible");
		}
	}

	@Test
	public void Validatesearchbox() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(hoverIntoDiscover).perform();
		Thread.sleep(2000);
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
			Thread.sleep(2000);
		}
		clickonManager.click();
		Thread.sleep(5000);
		WebElement searchfield = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//input[@class=\"text-gray-500 font-inter text-sm flex-1 py-2.5 outline-none hidden lg:block\"]")));

		if (searchfield.isDisplayed() && searchfield.isEnabled()) {
			logger.info(" Search field is visible and clickable");
			logger.info("Search field is visible and clickable");

			searchfield.click();
			Thread.sleep(2000);
			logger.info(" Search field clicked successfully");
		} else {
			logger.info(" Search field is NOT visible or clickable");
			logger.error(" Search field is NOT visible or clickable");
			Assert.fail("Search field validation failed");
		}

	}

	@Test
	public void ValidateExploreNow() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);
		Actions action1 = new Actions(driver);
		WebElement hoverintoexplorenow = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[normalize-space(.)=\"Explore now\"]")));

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
	public void ValidateNeedCounsellingform() throws InterruptedException {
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

		WebElement clickonManager = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"truncate whitespace-nowrap text-base text-blue-600 hover:underline\"]")));
		if (clickonManager.isDisplayed()) {
			logger.info("Manger Name is displayed");
		}
		clickonManager.click();
		Thread.sleep(5000);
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
	public void Clickonlogo() throws InterruptedException {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    Actions action = new Actions(driver);

		 
		    WebElement discoverMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
		    action.moveToElement(discoverMenu).perform();
		    logger.info("Hovered over Discover menu");

		    
		    WebElement collegesLink = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		    collegesLink.click();
		    Thread.sleep(2000);
		    logger.info("Clicked on Colleges link");

		    
		    js.executeScript("window.scrollBy(0,400)");
		    Thread.sleep(2000);
		    logger.info("Scrolled down 400px");

		   
		    WebElement firstCollege = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex'])[1]")));
		    firstCollege.click();
		    Thread.sleep(2000);
		    logger.info("Clicked on first college");

		   
		    WebElement managerLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//a[@class='truncate whitespace-nowrap text-base text-blue-600 hover:underline']")));
		    js.executeScript("arguments[0].scrollIntoView({block:'center'});", managerLink);
		    Thread.sleep(1000);
		    logger.info("Manager link is visible");

		    
		    managerLink.click();
		    Thread.sleep(2000);
		    logger.info("Clicked on Manager link");

		  
		    WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//img[@alt='Collegehai logo'])[2]")));
		    Assert.assertTrue(logo.isDisplayed(), "Logo should be visible");
		    Assert.assertTrue(logo.isEnabled(), "Logo should be clickable");

		    
		    logo.click();
		    Thread.sleep(3000);
		    logger.info("Clicked on the logo");

		    
		    String actualUrl = driver.getCurrentUrl();
		    String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai"; 
		    Assert.assertEquals(actualUrl, expectedUrl, "Clicking on the logo should navigate to home page");
		}

}
