package DiscoverCollege;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class Footer extends Launch {

	@Test
	public void VerifyFooterLinksCountAndText() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement discoverMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
		action.moveToElement(discoverMenu).perform();

		
		WebElement collegesLink = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		collegesLink.click();
		Thread.sleep(4000);

		
		wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//div[contains(@class,'college-listing') or contains(@class,'grid')]")));


		
		boolean found = false;
		long endTime = System.currentTimeMillis() + 20000; 
		while (System.currentTimeMillis() < endTime) {
		    try {
		        WebElement targetElement = driver.findElement(By.xpath("//div[normalize-space(.)=\"MBA Colleges (State)\"]"));
		        js.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center' });", targetElement);
		        found = true;
		        break;
		    } catch (NoSuchElementException e) {
		        js.executeScript("window.scrollBy(0, 800);"); 
		        Thread.sleep(1000);
		    }
		}

		if (!found) {
		    throw new RuntimeException("'Top IIMs' section not found after scrolling!");
		}

		
		List<WebElement> footerLinks = driver.findElements(By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));
		logger.info("Total footer links found: " + footerLinks.size());
		Assert.assertTrue(footerLinks.size() > 0, "No footer links found!");

		for (WebElement link : footerLinks) {
		    logger.info("Footer Link Text: " + link.getText());
		
		}
	}

	@Test
	public void VerifyFooterLinksCount() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000); 

		WebElement targetElement = driver
				.findElement(By.xpath("//div[@class='hidden lg:grid grid-cols-5 gap-6 max-w-full mx-auto']"));

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", targetElement);

		Thread.sleep(2000);

		List<WebElement> footerLinks = driver
				.findElements(By.xpath("//span[@class=\"text-[13px] text-black hover:underline leading-[15.15px] block\"]"));

		int actualCount = footerLinks.size();
		int expectedCount = 103;
		logger.info("Total Footer Links Found: " + actualCount);

		Assert.assertEquals(actualCount, expectedCount, "Footer links count mismatch!");
	}

	@Test
	public void ValidateFooterVisible() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000);

		 js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		    Thread.sleep(2000); 

		WebElement footerisdisplayed = driver.findElement(By.xpath("//div[@class=\"grid grid-cols-2 md:grid-cols-5 px-8 py-4 pb-8 md:py-12 md:pb-24 gap-y-6 gap-x-16 md:gap-x-7\"]"));
		if (footerisdisplayed.isDisplayed()) {
			logger.info("Footer is Displayed");
		} else {
			logger.info("Footer is not Displaying");
		}

	}

	@Test
	public void ValidatePagesIsvisibleinFooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000); //

		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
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
	public void ValidateSocialIconIncollege() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000); //

		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement validatesocialIcon = driver.findElement(By.xpath("//div[@class=\"hidden md:flex gap-4 items-center w-full justify-between\"]"));
		if (validatesocialIcon.isDisplayed()) {
			logger.info("Social Icon is visible on Homepage");
		} else {
			logger.info("Social icon Not visible");
		}

	}

	@Test
	public void ValidateCopyrightInfooter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action = new Actions(driver);

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).perform();

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(3000); //

		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(2000);

		WebElement copyright = driver.findElement(By.xpath("//p[normalize-space(text())=\"© 2025 CollegeHai | Unifyra Internet Pvt. Ltd. All rights reserved.\"]"));
		if (copyright.isDisplayed()) {
			logger.info("Coyp Right is visible");
		} else {
			logger.info("Copyright is not visible");
		}
	}

}
