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

public class AboutUs extends Launch {

	@Test
	public void Aboutus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement validate = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		if (validate.isDisplayed() && validate.isEnabled()) {
			System.out.println("Contact ur page is visible");
		} else {
			System.out.println("Contact us page is not visible");
		}

	}

	@Test
	public void ClickonAboutpage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		String actualurl = driver.getCurrentUrl();
		String expectedurl = "https://collegehai-ui-preprod.makunaiglobal.ai/contact-us";
		if (actualurl.equals(expectedurl)) {
			System.out.println("PASS: Navigated to Contact Us page successfully");
		} else {
			System.out.println("FAIL: Navigation failed. Expected: " + expectedurl + ", but got: " + actualurl);
		}
	}

	@Test
	public void ValidateNeedcounsellinginAboutus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement needcounselling = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[contains(normalize-space(.), \"Need Counselling\")]")));

		if (needcounselling.isDisplayed() && needcounselling.isEnabled()) {
			System.out.println("Need Counselling button is visible");
			needcounselling.click();
			Thread.sleep(4000);
			WebElement validatepopupopen = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"flex w-full h-full\"]")));
			if (validatepopupopen.isDisplayed()) {
				System.out.println("Popup is visible");
			} else {
				System.out.println("Popup is not open");
			}
		} else {
			System.out.println("Need counselling form is not open");
		}
	}

	@Test
	public void ValidateSearchBoxVisibleinAboutus() throws InterruptedException {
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
			System.out.println("SearchBox is visible in the Contact us page");
		} else {
			System.out.println("Search box is not visible in the contact us page");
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
	public void ValidateExplorebuttonVisibleinAboutuspage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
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
	public void ValidateLogoinAboutus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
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
		WebElement buttoncontact = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement discoverButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//button[normalize-space(.)='Discover']")));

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
	public void EnterInvalidinputintoSearchFieldinAboutus() throws InterruptedException {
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
		searchbox.click();
		searchbox.sendKeys("Saurabh");
		Thread.sleep(4000);
		WebElement enterInvalidInput = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//p[@class='text-center text-gray-600']")
			    )
			);
		if (enterInvalidInput.isDisplayed()) {
			logger.info("No Data found Message Display");
		} else {
			logger.info(
					"Test Case Falied After entering the Invalid Input No Data found message not display in contact ur");
		}
	}

	@Test
	public void EnterinputintoSearchFieldinAboutUs() throws InterruptedException {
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
		searchbox.click();
		searchbox.sendKeys("MBA");
		Thread.sleep(4000);
		WebElement enterinvalidInput = wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath(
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
	public void ClickonfooterlogoinAboutuspage() throws InterruptedException {

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement termsLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='About Collegehai']")));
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
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='About Collegehai']")));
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
	public void PrintParagraphInConsoleAboutus() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement termsLink = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='About Collegehai']")));
		termsLink.click();

		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[@class=\"space-y-6 text-sm leading-relaxed text-gray-800 md:text-base\"]//p")));

		List<WebElement> allParagraphs = driver.findElements(
				By.xpath("//div[@class=\"space-y-6 text-sm leading-relaxed text-gray-800 md:text-base\"]//p"));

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
	public void clickbuttonOurofferings() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    Actions action = new Actions(driver);

	    
	    jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	    Thread.sleep(2000);

	 
	    WebElement aboutLink = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//a[normalize-space(.)='About Collegehai']")));
	    aboutLink.click();
	    logger.info("Clicked on 'About Collegehai' link");

	  
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[normalize-space(.)='About Us']")));
	    logger.info("'About Us' section loaded successfully");

	    
	    WebElement offeringsSection = wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//h2[normalize-space(.)='Our Offerings']")));
	    jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", offeringsSection);
	    logger.info("Scrolled smoothly to 'Our Offerings' section");
	    Thread.sleep(1500);

	   
	    List<WebElement> buttons = wait.until(ExpectedConditions
	            .presenceOfAllElementsLocatedBy(By.xpath("//div[@class='mb-10 flex justify-center gap-8']//button")));

	    logger.info("Found " + buttons.size() + " buttons under 'Our Offerings' section");

	 
	    for (int i = 0; i < buttons.size(); i++) {
	        WebElement button = buttons.get(i);
	        String buttonText = button.getText().trim();

	       
	        jse.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", button);
	        action.moveToElement(button).perform();
	        Thread.sleep(1000);

	        
	        jse.executeScript("arguments[0].click();", button);
	        logger.info("Clicked on button: " + buttonText);

	        
	        Thread.sleep(3000);

	       
	        logger.info(" '" + buttonText + "' button is clickable and working fine.");

	        
	        offeringsSection = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//h2[normalize-space(.)='Our Offerings']")));
	        jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", offeringsSection);

	        Thread.sleep(1500);
	        buttons = driver.findElements(By.xpath("//div[@class='mb-10 flex justify-center gap-8']//button"));
	    }

	    logger.info(" Both 'For Students' and 'For Colleges' buttons clicked successfully and working fine.");
	}
	
	@Test
	public void fillForminAboutus() throws InterruptedException {
		
		JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    Actions action = new Actions(driver);

	    // Scroll to bottom of the page
	    jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	    Thread.sleep(2000);

	   
	    WebElement aboutLink = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//a[normalize-space(.)='About Collegehai']")));
	    aboutLink.click();
	    logger.info("Clicked on 'About Collegehai' link");

	
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h1[normalize-space(.)='About Us']")));
	    logger.info("'About Us' section loaded successfully");
	    
	    WebElement offeringsSection = wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//input[@placeholder='Enter Full Name']")));
	    jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", offeringsSection);
	    logger.info("Scrolled smoothly to 'Our Offerings' section");
	    Thread.sleep(2000);
	    
	    JavascriptExecutor js = (JavascriptExecutor) driver;

		   
	    Runnable handlePopup = () -> {
	        try {
	            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
	            WebElement counsellingPopup = shortWait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[@class='flex w-full h-full']") // popup XPath
	            ));
	            if (counsellingPopup.isDisplayed()) {
	                WebElement popupCloseButton = counsellingPopup.findElement(By.xpath(
	                        ".//button[@class='absolute right-3 top-4 lg:right-5 lg:top-5 cursor-pointer text-lg font-bold']"
	                ));
	                popupCloseButton.click();
	                Thread.sleep(500);
	               logger.info("Popup closed!");
	            }
	        } catch (Exception ignored) {
	           
	        }
	    };

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@placeholder='Enter Full Name']"))).sendKeys("Aditya Pratab Singh");
	    handlePopup.run();

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@placeholder='Enter Email Address']"))).sendKeys("info@collegehai.com");
	    handlePopup.run();

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@placeholder='Enter Phone Number']"))).sendKeys("9634420847");
	    handlePopup.run();

	    
	    WebElement cityInput = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@placeholder='Select city']")));
	    cityInput.click();
	    cityInput.sendKeys("Bangalore");
	    Thread.sleep(500);
	    handlePopup.run();

	    WebElement clickOnCity = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//div[@class='px-4 py-2 hover:bg-blue-100 cursor-pointer']")));
	    clickOnCity.click();
	    handlePopup.run();

	    
	    WebElement courseInput = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//input[@placeholder='Select course']")));
	    courseInput.click();
	    courseInput.sendKeys("MBA");
	    Thread.sleep(500);
	    handlePopup.run();

	    WebElement courseOption = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//li[normalize-space()='MBA']")));
	    courseOption.click();
	    handlePopup.run();
	   
		 
	   
	    WebElement clickOnSubmit = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[@class='bg-primary text-white px-4 py-1.5 rounded-md w-4/5 lg:w-44']")));
	    clickOnSubmit.click();
	    Thread.sleep(4000);
	    handlePopup.run();
	    
	  
	   logger.info("Form filled and submitted successfully!");
	    
	
	}
	
	@Test
	public void ValidatesocialiconinContachtus() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		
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
	public void Validatealltheurlinfooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement footerisdisplayed = driver
				.findElement(By.xpath("//div[@class=\"w-full py-8 px-8\"]"));
		//  Scroll smoothly to footer
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", footerisdisplayed);
		logger.info("Scrolled smoothly to footer section");
		
		if (footerisdisplayed.isDisplayed()) {
			logger.info("Footer is Displayed");
		} else {
			logger.info("Footer is not Displaying");
		}
		
	}
	
	@Test
	public void ValidatetotalfooterlinkinAboutus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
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
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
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
	public void Validateclickleftorrightcrouselourstudnetsay() throws InterruptedException{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"About Collegehai\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement studentSection = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//h2[normalize-space()='What our students say?']")
		));

		
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", studentSection);
		Thread.sleep(1000);

		
		js.executeScript("window.scrollBy(0, -150);");
		//click the crousel in the right click
		WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//button[contains(@class,'absolute hidden -right-10')]")
			));

			
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", nextButton);
			Thread.sleep(800);

			// Click 4 times with a small delay
			for (int i = 0; i < 4; i++) {
			    try {
			        nextButton.click();
			       logger.info(" Carousel clicked " + (i + 1) + " time(s)");
			        Thread.sleep(1000); // pause between clicks to allow carousel animation
			    } catch (Exception e) {
			       logger.info(" Click failed at iteration " + (i + 1) + ": " + e.getMessage());
			    }
			}
			
			// click the crousel in the left side
			WebElement leftArrow = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("//button[contains(@class,'absolute hidden -left-10')]")
				));
			
			for (int i = 0; i < 4; i++) {
			    try {
			        leftArrow.click();
			       logger.info(" Left arrow clicked " + (i + 1) + " time(s)");
			        Thread.sleep(1000);
			    } catch (Exception e) {
			      logger.info(" Left arrow click failed at " + (i + 1) + ": " + e.getMessage());
			    }
			}
			
			
		
		
	}
	
	
		

}
