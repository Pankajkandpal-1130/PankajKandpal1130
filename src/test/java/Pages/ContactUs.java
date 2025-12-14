package Pages;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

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

public class ContactUs extends Launch {

	@Test
	public void Contactus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement validate = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		if (validate.isDisplayed() && validate.isEnabled()) {
			logger.info("Contact ur page is visible");
		} else {
			logger.info("Contact us page is not visible");
		}

	}

	@Test
	public void Clickoncontactuspage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		String actualurl = driver.getCurrentUrl();
		String expectedurl = "https://collegehai-ui-preprod.makunaiglobal.ai/contact-us";
		if (actualurl.equals(expectedurl)) {
			logger.info("PASS: Navigated to Contact Us page successfully");
		} else {
			logger.info("FAIL: Navigation failed. Expected: " + expectedurl + ", but got: " + actualurl);
		}
	}

	@Test
	public void ValidateNeedcounsellingisvisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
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
	public void ValidateSearchBoxVisibleinContactus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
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
	public void EnterinputintoSearchField() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement searchbox = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@placeholder=\"Search for colleges, exams, courses and more...\"]")));
		searchbox.click();

		WebElement validatepopupOpen = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class=\"absolute top-[5.2rem] left-1/2 transform -translate-x-1/2 w-full max-w-[56rem] max-h-[65rem] overflow-y-auto hide-scrollbar bg-white z-[1000] p-5 rounded-lg shadow-lg\"]")));
		if (validatepopupOpen.isDisplayed() && validatepopupOpen.isEnabled()) {
			logger.info("After click on the searchbox popup is open");
		} else {
			logger.info("Popup is not open");
		}
	}

	@Test
	public void EnterInvalidinputintoSearchField() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		buttoncontact.click();
		Thread.sleep(4000);

		WebElement searchbox = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@placeholder=\"Search for colleges, exams, courses and more...\"]")));
		searchbox.click();
		searchbox.sendKeys("Saurabh");
		Thread.sleep(4000);
		WebElement enterinvalidInput = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[@class=\"text-center text-gray-600\"]")));
		if (enterinvalidInput.isDisplayed()) {
			logger.info("No Data found Message Display");
		} else {
			logger.info(
					"Test Case Falied After entering the Invalid Input No Data found message not display in contact ur");
		}
	}

	@Test
	public void ValidateLogo() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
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
	public void ValidateExplorebuttonVisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		Actions actions = new Actions(driver);
		WebElement hoverintoexplorenow = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class=\"flex items-center gap-x-1 w-full tracking-tight text-sm 2xl:text-base 2xl:ml-4 px-4 py-2.5 rounded-full font-medium text-black bg-black bg-opacity-5\"]")));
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
	public void ValidarehoverintotheDiscoverbutton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		
		WebElement contactUsButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='Contact Us']")));
		contactUsButton.click();
		Thread.sleep(4000);

		// Step 3️⃣ Locate the Discover button (in black color text)
		WebElement discoverButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-black\"]")));

		// Step 4️⃣ Hover over the Discover button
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
	public void ValidateGetInTouchInContactUsPage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		
		WebElement contactUsButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)='Contact Us']")));
		contactUsButton.click();
		Thread.sleep(4000);

		
		WebElement addressElement = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='leading-relaxed text-gray-600']")));
		String addressText = addressElement.getText();
		logger.info("📍 Address: " + addressText);

		
		WebElement contactDetails = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='mb-12 space-y-4']")));
		String contactText = contactDetails.getText();
		logger.info("📧 Mail & Phone: " + contactText);

		
		String expectedMail = "info@collegedunia.com"; // example — replace with your real email
		String expectedAddress = "Collegedunia Web Pvt. Ltd., New Delhi"; // example

		if (contactText.contains(expectedMail)) {
			logger.info(" Email ID verified: " + expectedMail);
		} else {
			logger.info(" Email ID not found or incorrect.");
		}

		if (addressText.contains(expectedAddress)) {
			logger.info(" Address verified successfully.");
		} else {
			logger.info(" Address not matching expected.");
		}
	}

	@Test
	
	public void FillDetails() throws InterruptedException {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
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

		   
		    js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		    Thread.sleep(1000);
		    handlePopup.run();

		    // Step 2️⃣ Click Contact Us button
		    WebElement contactUsButton = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//a[normalize-space(.)='Contact Us']")));
		    contactUsButton.click();
		    Thread.sleep(2000);
		    handlePopup.run();

		    js.executeScript("window.scrollBy(0,200)");

		   
		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder='Enter Full Name']"))).sendKeys("Aditya Pratab Singh");
		    handlePopup.run();

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder='Enter Email Address']"))).sendKeys("info@collegehai.com");
		    handlePopup.run();

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder='Enter Phone Number']"))).sendKeys("9773785604");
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
	public void FilldetailsUsingCrousel() throws InterruptedException {
		
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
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

		    js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		    Thread.sleep(1000);
		    handlePopup.run();

		  
		    WebElement contactUsButton = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//a[normalize-space(.)='Contact Us']")));
		    contactUsButton.click();
		    Thread.sleep(2000);
		    handlePopup.run();

		    js.executeScript("window.scrollBy(0,200)");

		    // Step 3️⃣ Fill Name, Email, Phone
		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder='Enter Full Name']"))).sendKeys("Aditya Pratab Singh");
		    handlePopup.run();

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder='Enter Email Address']"))).sendKeys("info@collegehai.com");
		    handlePopup.run();

		    wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder='Enter Phone Number']"))).sendKeys("9773785604");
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

		    // Step 5️⃣ Select Course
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
		    
		    WebElement clickonpopup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class=\"absolute top-0.5 left-0.5 w-4 h-4 bg-white rounded-full transition-transform duration-300 \"]")));
			  clickonpopup.click();
			  handlePopup.run();
			  

		    // Step 6️⃣ Submit Form
		    WebElement clickOnSubmit = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//button[@class='bg-primary text-white px-4 py-1.5 rounded-md w-4/5 lg:w-44']")));
		    clickOnSubmit.click();
		    Thread.sleep(4000);
		    handlePopup.run();
		    
		  
		    logger.info("Form filled and submitted successfully!");
		}

	

	
	@Test
	public void ValidateCopyrightinFooterinContactus() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		
		WebElement copyright = driver.findElement(By.xpath("//p[normalize-space(.)='© 2025 CollegeHai | Unifyra Internet Pvt. Ltd. All rights reserved.']"));
		if(copyright.isDisplayed()) {
			logger.info("Coyp Right is visible");
		}
		else {
			logger.info("Copyright is not visible");
		}
		
	}
	
	@Test
	public void ValidatesocialiconinContachtus() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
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
	public void ValidateAllcollegefooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
		buttoncontact.click();
		Thread.sleep(4000);
		
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement footerisdisplayed = driver
				.findElement(By.xpath("//div[@class=\"w-full py-8 px-8\"]"));
		// ✅ Scroll smoothly to footer
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", footerisdisplayed);
		logger.info("Scrolled smoothly to footer section");
		
		if (footerisdisplayed.isDisplayed()) {
			logger.info("Footer is Displayed");
		} else {
			logger.info("Footer is not Displaying");
		}
		
	}
	
	@Test
	public void Validatetotalfooterlink() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);
		WebElement buttoncontact = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space(.)=\"Contact Us\"]")));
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

		//  Validate count of footer links
		int actualCount = footerLinks.size();
		int expectedCount = 103;

		logger.info("Total Footer Links Found: " + actualCount);
		Assert.assertEquals(actualCount, expectedCount, "Footer links count mismatch!");
	}
	
	
}
