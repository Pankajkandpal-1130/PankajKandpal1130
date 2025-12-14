package Pages;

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

public class privacyPolicy extends Launch {

	public void privacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement validate = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		if (validate.isDisplayed() && validate.isEnabled()) {
			logger.info("Contact ur page is visible");
		} else {
			logger.info("Contact us page is not visible");
		}
	}

	@Test
	public void ClickonthePrivacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		String actualurl = driver.getCurrentUrl();
		String expectedurl = "https://collegehai-ui-preprod.makunaiglobal.ai/privacy-policy";
		if (actualurl.equals(expectedurl)) {
			logger.info("PASS: Navigated to Contact Us page successfully");
		} else {
			logger.info("FAIL: Navigation failed. Expected: " + expectedurl + ", but got: " + actualurl);
		}
	}

	@Test
	public void ValidateNeedcounsellinginprivacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement needcounselling = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[contains(normalize-space(.), \"Need Counselling\")]")));

		if (needcounselling.isDisplayed() && needcounselling.isEnabled()) {
			logger.info("Need Counselling button is visible");
			needcounselling.click();
			Thread.sleep(4000);
			WebElement validatepopupopen = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"flex w-full h-full\"]")));
			if (validatepopupopen.isDisplayed()) {
				logger.info("Popup is visible");
			} else {
				logger.info("Popup is not open");
			}
		} else {
			logger.info("Need counselling form is not open");
		}
	}

	@Test
	public void ValidateSearchBoxVisibleinprivacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement searchbox = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@placeholder=\"Search for colleges, exams, courses and more...\"]")));
		if (searchbox.isDisplayed() && searchbox.isEnabled()) {
			logger.info("SearchBox is visible in the Contact us page");
		} else {
			logger.info("Search box is not visible in the contact us page");
		}
	}

	@Test
	public void ValidateCopyrightinFooterinTermsandconditions() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement copyright = driver.findElement(By.xpath(
				"//p[normalize-space() = \"© 2025 CollegeHai | Unifyra Internet Pvt. Ltd. All rights reserved.\"]"));
		if (copyright.isDisplayed()) {
			logger.info("Coyp Right is visible");
		} else {
			logger.info("Copyright is not visible");
		}
	}

	@Test
	public void ValidateExplorebuttonVisibleinprivacyolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		Actions actions = new Actions(driver);
		WebElement hoverintoexplorenow = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()=\"Explore now\"]")));
		actions.click(hoverintoexplorenow).build().perform();
		Thread.sleep(4000);
		if (hoverintoexplorenow.isDisplayed() && hoverintoexplorenow.isEnabled()) {
			logger.info("Explore Now button is visible");
			WebElement validatepopup = wait.until(ExpectedConditions
					.elementToBeClickable(By.xpath("//div[@class=\"flex h-full w-full min-h-[70vh] max-h-[70vh]\"]")));
			if (validatepopup.isDisplayed()) {
				logger.info("Popup is open");
			} else {
				logger.info("After hover into the explore now Popup is not open");
			}
		} else {
			logger.info("Explore Now button is not visible");
		}

	}

	@Test
	public void ValidateLogoinprivacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement logo = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@alt=\"Collegehai logo\"])[2]")));
		if (logo.isDisplayed() && logo.isEnabled()) {
			logger.info("Logo is visible in the Homepage");
			logger.info("If Validate Logo is visible Then I check to click on the Logo is it working or not");
			logo.click();
			Thread.sleep(4000);
		} else {
			logger.info("Logo is not visible in the Home page");
		}

	}

	@Test
	public void validateDiscoverPopupOpensAndCollegesInIndiaIsVisibleinTermsandConditions()
			throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement discoverButton = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(.)='Discover']")));

		actions.moveToElement(discoverButton).perform();
		Thread.sleep(4000);

		WebElement popupMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//ul[contains(@class,'grid-cols-2') and contains(@class,'gap-y-2')]")));

		if (popupMenu.isDisplayed()) {
			logger.info(" Popup is open after hovering on Discover.");
		} else {
			logger.info(" Popup not visible after hover.");
		}
	}

	@Test
	public void EnterInvalidinputintoSearchFieldinprivacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement searchbox = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@placeholder=\"Search for colleges, exams, courses and more...\"]")));
		searchbox.click();
		searchbox.sendKeys("Saurabh");
		Thread.sleep(4000);
		WebElement enterInvalidInput = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='text-center text-gray-600']")));
		if (enterInvalidInput.isDisplayed()) {
			logger.info("No Data found Message Display");
		} else {
			logger.info(
					"Test Case Falied After entering the Invalid Input No Data found message not display in contact ur");
		}
	}

	@Test
	public void EnterinputintoSearchFieldinprivacypolicy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement searchbox = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@placeholder=\"Search for colleges, exams, courses and more...\"]")));
		searchbox.click();
		searchbox.sendKeys("MBA");
		Thread.sleep(4000);
		WebElement enterinvalidInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"(//a[@class=\"flex items-center gap-x-2 justify-between hover:bg-gray-100 p-2 rounded-lg transition-colors duration-150\"])[1]")));
		if (enterinvalidInput.isDisplayed()) {
			logger.info("No Data found Message Display");
		} else {
			logger.info(
					"Test Case Falied After entering the Invalid Input No Data found message not display in contact ur");
		}
		Actions action = new Actions(driver);
		action.moveToElement(enterinvalidInput).click().perform();
		Thread.sleep(6000);
	}

	@Test
	public void Clickonfooterlogoinprivacypolicypage() throws InterruptedException {

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement termsLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='Privacy Policy']")));
		termsLink.click();
		// wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class=\"flex
		// flex-col w-full items-center md:items-start text-white
		// justify-between\"]")));

		long scrollHeight = (long) jse.executeScript("return document.body.scrollHeight");
		for (int y = 0; y < scrollHeight; y += 300) {
			jse.executeScript("window.scrollTo(0, arguments[0]);", y);
			Thread.sleep(500);
		}

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);

		WebElement clickonfooterlogo = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt=\"College Hai Logo\"]")));
		if (clickonfooterlogo.isDisplayed() && clickonfooterlogo.isEnabled()) {

			logger.info("Logo is visible");
			clickonfooterlogo.click();
			Thread.sleep(2000);

		}

	}

	@Test
	public void clickonfootercrouselButton() throws InterruptedException {

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement termsLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='Privacy Policy']")));
		termsLink.click();
		// wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[@class='text-sm']")));

		long scrollHeight = (long) jse.executeScript("return document.body.scrollHeight");
		for (int y = 0; y < scrollHeight; y += 300) {
			jse.executeScript("window.scrollTo(0, arguments[0]);", y);
			Thread.sleep(500);

		}

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);

		WebElement clickonscrolltotop = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label=\"Scroll to top\"]")));
		if (clickonscrolltotop.isDisplayed() && clickonscrolltotop.isEnabled()) {
			clickonscrolltotop.click();
			Thread.sleep(2000);
		}
	}

	@Test
	public void validateAlldataintoPtags() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement termsLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='Privacy Policy']")));
		termsLink.click();

		List<WebElement> printOnConsole = wait.until(
				ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[@class='text-sm capitalize']")));

		// Print each element's text in console
		for (WebElement element : printOnConsole) {
			logger.info(element.getText());
		}

		List<WebElement> allParagraphs = driver.findElements(By.xpath("//p[@class=\"text-sm\"]"));

		logger.info("===== TERMS & CONDITIONS CONTENT =====");
		for (int i = 0; i < allParagraphs.size(); i++) {
			String paragraphText = allParagraphs.get(i).getText().trim();
			if (!paragraphText.isEmpty()) {
				logger.info("Paragraph " + (i + 1) + ":");
				logger.info(paragraphText);
				logger.info("--------------------------------------");
			}
		}
		logger.info("===== END OF CONTENT =====");

	}

	@Test
	public void Validatesocialiconinprivacypolicypage() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement validatesocialIcon = driver
				.findElement(By.xpath("//div[@class=\"hidden md:flex gap-4 items-center w-full justify-between\"]"));
		if (validatesocialIcon.isDisplayed()) {
			logger.info("Social Icon is visible on Homepage");
		} else {
			logger.info("Social icon Not visible");
		}
	}

	@Test
	public void Validatealltheurlinfooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement footerisdisplayed = driver.findElement(By.xpath("//div[@class=\"w-full py-8 px-8\"]"));
		// Scroll smoothly to footer
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", footerisdisplayed);
		logger.info("Scrolled smoothly to footer section");

		if (footerisdisplayed.isDisplayed()) {
			logger.info("Footer is Displayed");
		} else {
			logger.info("Footer is not Displaying");
		}

	}

	@Test
	public void Validatetotalfooterlinkinprivacypolicypage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		List<WebElement> footerLinks = driver.findElements(
				By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));

		if (!footerLinks.isEmpty()) {
			WebElement lastLink = footerLinks.get(footerLinks.size() - 1);
			jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'end'});", lastLink);
			logger.info("Scrolled smoothly to the bottom of footer.");
		} else {
			logger.warn("No footer links found to scroll to!");
		}

		int actualCount = footerLinks.size();
		int expectedCount = 103;

		logger.info("Total Footer Links Found: " + actualCount);
		Assert.assertEquals(actualCount, expectedCount, "Footer links count mismatch!");

	}

	@Test
	public void ValidatePagesIsvisibleinFooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement validatePages = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[@class=\"text-sm leading-relaxed hover:text-gray-300 transition-colors\"]")));

		if (validatePages.isDisplayed()) {
			logger.info("Pages is visible in the colleges pages");
		} else {
			logger.info("Pages is not visible in the colleges page");
		}
	}

	@Test
	public void FillDetailsinNeedCounsellings() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(4000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement needcounselling = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[contains(normalize-space(.), \"Need Counselling\")]")));

		if (needcounselling.isDisplayed() && needcounselling.isEnabled()) {
			logger.info("Need Counselling button is visible");
			needcounselling.click();
			Thread.sleep(4000);
			WebElement validatepopupopen = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"flex w-full h-full\"]")));
			if (validatepopupopen.isDisplayed()) {
				logger.info("Popup is visible");
			} else {
				logger.info("Popup is not open");
			}
		} else {
			logger.info("Need counselling form is not open");
		}

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Full Name']")))
				.sendKeys("Aditya Pratab Singh");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Email Address']")))
				.sendKeys("info@collegehai.com");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Phone Number']")))
				.sendKeys("9773785604");

		WebElement cityInput = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Select city']")));
		cityInput.click();
		cityInput.sendKeys("Bangalore");
		Thread.sleep(500);

		WebElement clickOnCity = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@class='px-4 py-2 hover:bg-blue-100 cursor-pointer']")));
		clickOnCity.click();

		WebElement courseInput = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Select course']")));
		courseInput.click();
		courseInput.sendKeys("MBA");
		Thread.sleep(500);

		WebElement courseOption = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='MBA']")));
		courseOption.click();

		WebElement clickOnSubmit = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[@class='bg-primary text-white px-4 py-1.5 rounded-md w-4/5 lg:w-44']")));
		clickOnSubmit.click();
		Thread.sleep(4000);

	}
	
	@Test
	public void fillDetailsusingcrouselinOnlineclass() throws InterruptedException {WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	JavascriptExecutor jse = (JavascriptExecutor) driver;
	jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	Thread.sleep(4000);
	WebElement buttoncontact = wait
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Privacy Policy\"]")));
	buttoncontact.click();
	Thread.sleep(4000);

	WebElement needcounselling = wait.until(ExpectedConditions
			.elementToBeClickable(By.xpath("//span[contains(normalize-space(.), \"Need Counselling\")]")));

	if (needcounselling.isDisplayed() && needcounselling.isEnabled()) {
		logger.info("Need Counselling button is visible");
		needcounselling.click();
		Thread.sleep(4000);
		WebElement validatepopupopen = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"flex w-full h-full\"]")));
		if (validatepopupopen.isDisplayed()) {
			logger.info("Popup is visible");
		} else {
			logger.info("Popup is not open");
		}
	} else {
		logger.info("Need counselling form is not open");
	}

	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Full Name']")))
			.sendKeys("Aditya Pratab Singh");

	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Email Address']")))
			.sendKeys("info@collegehai.com");

	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Phone Number']")))
			.sendKeys("9773785604");

	WebElement cityInput = wait
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Select city']")));
	cityInput.click();
	cityInput.sendKeys("Bangalore");
	Thread.sleep(500);

	WebElement clickOnCity = wait.until(ExpectedConditions
			.elementToBeClickable(By.xpath("//div[@class='px-4 py-2 hover:bg-blue-100 cursor-pointer']")));
	clickOnCity.click();

	WebElement courseInput = wait
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Select course']")));
	courseInput.click();
	courseInput.sendKeys("MBA");
	Thread.sleep(500);

	WebElement courseOption = wait
			.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='MBA']")));
	courseOption.click();
	
	 WebElement clickonpopup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class=\"absolute top-0.5 left-0.5 w-4 h-4 bg-white rounded-full transition-transform duration-300 \"]")));
	  clickonpopup.click();
	 
	WebElement clickOnSubmit = wait.until(ExpectedConditions.elementToBeClickable(
			By.xpath("//button[@class='bg-primary text-white px-4 py-1.5 rounded-md w-4/5 lg:w-44']")));
	clickOnSubmit.click();
	Thread.sleep(4000);
		
	}
	
	
	@Test
	public void ValidateNeedcounsellingbuttonvisible() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement termsLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='Privacy Policy']")));
		termsLink.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		long scrollHeight = (long) js.executeScript("return document.body.scrollHeight");

		for (int i = 0; i < scrollHeight; i += 300) {
		    js.executeScript("window.scrollTo(0, " + i + ")");
		    Thread.sleep(400);
		}
	WebElement clickontheschedulejob = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//button[normalize-space(.)=\"Schedule a Free Counseling Session\"])[2]")));
	clickontheschedulejob.click();
	
	Thread.sleep(4000);
	logger.info("Click on the Scheule button");
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Full Name']")))
	.sendKeys("Aditya Pratab Singh");
	Thread.sleep(4000);
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Email Address']")))
	.sendKeys("info@collegehai.com");
Thread.sleep(4000);
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter Phone Number']")))
	.sendKeys("9773785604");
Thread.sleep(4000);
WebElement cityInput = wait
	.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Select city']")));
cityInput.click();
cityInput.sendKeys("Bangalore");
Thread.sleep(500);

WebElement clickOnCity = wait.until(ExpectedConditions
	.elementToBeClickable(By.xpath("//div[@class='px-4 py-2 hover:bg-blue-100 cursor-pointer']")));
clickOnCity.click();
Thread.sleep(4000);

WebElement courseInput = wait
	.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Select course']")));
courseInput.click();
courseInput.sendKeys("MBA");
Thread.sleep(500);

WebElement courseOption = wait
	.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='MBA']")));
courseOption.click();
Thread.sleep(4000);

WebElement clickOnSubmit = wait.until(ExpectedConditions.elementToBeClickable(
	By.xpath("//button[@class='bg-primary text-white px-4 py-1.5 rounded-md w-4/5 lg:w-44']")));
clickOnSubmit.click();
	
		
		
	}
	
	

}
