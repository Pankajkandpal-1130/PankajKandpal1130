package DiscoverCollege;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class CollegeListing extends Launch {

	
	//This test case is not Added in the framework After fix the developer end so I put
	
	@Test
	public void validateAllColleges() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000); // wait for page to load

		Set<String> processedColleges = new HashSet<>();
		boolean endOfPage = false;

		while (!endOfPage) {

			js.executeScript("window.scrollBy(0,400)");
			Thread.sleep(3000);

			List<WebElement> colleges = driver
					.findElements(By.xpath("//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex']"));

			boolean newCollegeFound = false;

			for (WebElement college : colleges) {
				String name = college.getText().trim();

				if (!processedColleges.contains(name)) {
					processedColleges.add(name);
					newCollegeFound = true;

					String clickScript = "window.open(arguments[0].querySelector('a').href,'_blank');";
					js.executeScript(clickScript, college);

					ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
					driver.switchTo().window(tabs.get(tabs.size() - 1));

					Thread.sleep(2000); // wait for page load
					logger.info(name + " --> " + driver.getCurrentUrl());

					driver.close();
					driver.switchTo().window(tabs.get(0));
				}
			}

			if (!newCollegeFound) {

				endOfPage = true;
			}
		}

		logger.info(" Completed. Total colleges processed: " + processedColleges.size());
	}

	@Test
	public void ScrapAlltheCollegesname() throws InterruptedException {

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
		String expectedCollegeUrlPart = "colleges/iit-bombay/college-info";
		clickOnCollege.click();
		Thread.sleep(2000);
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		int totalLinks = allLinks.size();
		logger.info("Total number of links on the college page: " + totalLinks);

		for (int i = 0; i < totalLinks; i++) {
			logger.info("Link " + (i + 1) + ": " + allLinks.get(i).getAttribute("href"));
		}

		Assert.assertTrue(totalLinks > 0, " No links found on the college page!");
	}

	@Test
	public void validateCollege() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(4000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		Set<String> printedColleges = new HashSet<>();
		int sameCountCounter = 0;

		while (true) {

			js.executeScript("window.scrollBy(0,400)");

			Thread.sleep(4000);

			List<WebElement> colleges = driver
					.findElements(By.xpath("//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex']"));
			boolean newCollegeFound = false;

			for (WebElement college : colleges) {
				String name = college.getText().trim();
				if (!printedColleges.contains(name)) {
					logger.info(" " + name);
					printedColleges.add(name);
					newCollegeFound = true;
				}
			}

			if (!newCollegeFound)
				sameCountCounter++;
			else
				sameCountCounter = 0;

			if (sameCountCounter >= 3) {
				logger.info(" End of page reached. Total unique colleges: " + printedColleges.size());
				break;
			}
		}
	}

	@Test
	public void Validatelogoincollegelisting() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		JavascriptExecutor jse = (JavascriptExecutor) driver;

		jse.executeScript("window.scrollBy(0,400)");
		Thread.sleep(3000);

		WebElement logo = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//img[@alt=\"Indian Institute of Technology Mumbai Logo\"]")));

		Assert.assertTrue(logo.isDisplayed(), "College logo is NOT displayed!");
		logger.info("Logo is displayed successfully.");

	}

	@Test
	public void ValidateCollegeInfoNewTab() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		WebElement collegeInfoLink = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//a[contains(@href,'/college-info')][normalize-space()='College Info']")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", collegeInfoLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER); // CONTROL + ENTER opens in new tab
		collegeInfoLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1)); // Switch to newly opened tab
		Thread.sleep(2000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/college-info";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch!");

		logger.info("URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void ValidateCoursesInfoNewTab() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		WebElement coursesInfoLink = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//a[@href='/colleges/iit-bombay/courses'][normalize-space()='Courses']")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", coursesInfoLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER); // CONTROL + ENTER opens in new tab
		coursesInfoLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1)); // Switch to newly opened tab
		Thread.sleep(2000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/courses";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch!");

		logger.info("Courses URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void ValidateFeesInfoNewTab() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		WebElement feesLink = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//a[@href='/colleges/iit-bombay/fees'][normalize-space()='Fees']")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", feesLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER); // CONTROL + ENTER opens in new tab
		feesLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1)); // Switch to newly opened tab
		Thread.sleep(2000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/fees";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch!");

		logger.info("Fees URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void validateReviewsAndRatings() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		WebElement reviewsLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//a[@href='/colleges/iit-bombay/reviews-and-ratings'][normalize-space()='Reviews and Ratings']")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", reviewsLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER); // CONTROL + ENTER opens in new tab
		reviewsLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1)); // Switch to newly opened tab
		Thread.sleep(2000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/reviews-and-ratings";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch!");
		logger.info("Reviews and Ratings URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void validateAdmission() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(500);
		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		WebElement admissionLink = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@href='/colleges/iit-bombay/admission']")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
				admissionLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER);
		admissionLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		Thread.sleep(1000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/admission";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch for Admission page!");
		logger.info("Admission URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void validatePlacements() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(500);
		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		WebElement placementsLink = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@href='/colleges/iit-bombay/placements']")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
				placementsLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER);
		placementsLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		Thread.sleep(1000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/placements";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch for Placements page!");
		logger.info("Placements URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void validateCutoff() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(500);

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		WebElement cutoffLink = new WebDriverWait(driver, Duration.ofSeconds(10)).until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@href='/colleges/iit-bombay/cutoff']")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
				cutoffLink);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER);
		cutoffLink.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		Thread.sleep(1000);

		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/cutoff";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch for Cutoff page!");
		logger.info("Cutoff URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void validateSeeMoreButton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(500);

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		WebElement seeMoreButton = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//body//main//div//div//div//div[1]//div[1]//div[1]//div[2]//div[2]//div[2]//div[1]//a[8]")));
		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", seeMoreButton);
		Thread.sleep(500);

		String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER);
		seeMoreButton.sendKeys(clickLink);

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		Thread.sleep(1000);

		String actualUrl = driver.getCurrentUrl();

		String expectedUrl = "https://collegehai-ui-preprod.makunaiglobal.ai/colleges/iit-bombay/college-info";
		Assert.assertEquals(actualUrl, expectedUrl, "URL mismatch for See More page!");
		logger.info("See More URL validation passed: " + actualUrl);

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test
	public void validateApplyNowButtonVisibility() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(500);

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		WebElement applyNowButton = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div//div//div[2]//div[1]//div[1]//div[1]//div[5]//div[1]//button[1]//div[1]//div[1]")));
		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", applyNowButton);
		Thread.sleep(500);

		if (applyNowButton.isDisplayed()) {
			logger.info("Apply Now button is visible.");
		} else {
			Assert.fail("Apply Now button is NOT visible!");
		}
	}

	@Test
	public void ValidateApplynowbuttonvisibility() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(500);

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		
		WebElement customButton = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div//div//div[2]//div[1]//div[1]//div[1]//div[5]//div[2]//button[1]//p[1]")));
		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", customButton);
		Thread.sleep(500);

		
		if (customButton.isDisplayed()) {
			logger.info("Button is visible.");
		} else {
			Assert.fail("Button is NOT visible!");
		}
	}

	@Test
	public void Validatepackage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		WebElement validatepackage = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//body//main//div//div//div//div[1]//div[1]//div[1]//div[3]")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", validatepackage);
		Thread.sleep(500);

		if (validatepackage.isDisplayed()) {
			logger.info("Apply Now button is visible.");
		} else {
			Assert.fail("Apply Now button is NOT visible!");
		}
	}

	@Test
	public void ValidateCheckVisibilityPopup() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		
		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		
		WebElement checkVisibilityButton = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div//div//div[2]//div[1]//div[1]//div[1]//div[5]//div[2]//button[1]//p[1]")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", checkVisibilityButton);
		Thread.sleep(500);

		
		checkVisibilityButton.click();
		Thread.sleep(2000);

		
		WebElement popup = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='py-4 px-10 ']")));
		if (popup.isDisplayed()) {
			logger.info("Check Visibility popup is displayed successfully.");
		} else {
			Assert.fail("Check Visibility popup is NOT displayed!");
		}
	}

	@Test
	public void ValidateApplyNowPopup() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();

		
		WebElement applyNowButton = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div//div//div[2]//div[1]//div[1]//div[1]//div[5]//div[2]//button[1]//p[1]")));
		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", applyNowButton);
		Thread.sleep(500);

	
		applyNowButton.click();
		Thread.sleep(2000);

		WebElement popup = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='py-4 px-10 ']")));
		if (popup.isDisplayed()) {
			logger.info("Apply Now popup is displayed successfully.");
		} else {
			Assert.fail("Apply Now popup is NOT displayed!");
		}
	}

	
	
	// After fix in the developer end so please add on the framework
	@Test
	public void validateTotalColleges() throws InterruptedException {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    Actions action = new Actions(driver);
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    
	    WebElement discoverMenu = driver.findElement(By.xpath(
	            "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
	    action.moveToElement(discoverMenu).build().perform();
	    Thread.sleep(500);

	   
	    WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
	    collegesLink.click();
	    Thread.sleep(4000);

	  
	    Set<String> uniqueColleges = new HashSet<>();
	    int sameCountCounter = 0;

	    while (true) {
	        
	        js.executeScript("window.scrollBy(0,400)");
	        Thread.sleep(3000); 

	     
	        List<WebElement> colleges = driver.findElements(By.xpath("//p[@class='hidden flex-wrap gap-2 pb-1 lg:flex']"));
	        boolean newCollegeFound = false;

	        for (WebElement college : colleges) {
	            String name = college.getText().trim();
	            if (!uniqueColleges.contains(name)) {
	                uniqueColleges.add(name);
	                newCollegeFound = true;
	            }
	        }

	       
	        if (!newCollegeFound) sameCountCounter++;
	        else sameCountCounter = 0;

	       
	        if (sameCountCounter >= 3) break;
	    }

	   
	    int totalColleges = uniqueColleges.size();
	    logger.info(" Total unique colleges found: " + totalColleges);
	    Assert.assertTrue(totalColleges > 0, "No colleges found on the page!");
	}
}
