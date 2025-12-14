package DiscoverCollege;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class HomeHeader extends Launch {

	@Test
	public void Validateheader() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
		clickoncolleges.click();
		Thread.sleep(2000);

		String actualText = driver.findElement(By.xpath(
				"//h1[@class=\"mx-auto w-[95%] text-xl font-bold leading-tight text-primary md:w-[90%] md:text-2xl\"]"))
				.getText();

		String expectedText = "Top Colleges in India 2025 : Rankings, Courses, Fees, Placements";

		Assert.assertEquals(actualText, expectedText, "Heading text does not match!");
	}

	@Test
	public void clickonHomeButton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);

		// Hover on Discover menu
		WebElement hoverIntoDiscover = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")
		    )
		);

		action.moveToElement(hoverIntoDiscover).perform();

		
		WebElement clickOnColleges = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        By.xpath("(//a[@href='/colleges-in-india'])[1]")
		    )
		);
		clickOnColleges.click();
		Thread.sleep(4000);

		
		WebElement clickOnHome = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        By.xpath("(//img[@alt='Collegehai logo'])[2]")
		    )
		);
		clickOnHome.click();

		
		wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[@class='min-h-[288px] lg:min-h-[480px]']")
		    )
		);
		
		logger.info("User safely land on Homepage");
	}

	@Test
	public void ContentwriterNamevisible() throws InterruptedException {
		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
		clickoncolleges.click();
		Thread.sleep(2000);

		WebElement validateName = driver.findElement(By.xpath("//div[@class=\"my-2 flex items-center gap-x-2\"]"));
		logger.info(validateName.getText());
	}

	@Test
	public void validatereadMorebutton() throws InterruptedException {
		
		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
		clickoncolleges.click();
		Thread.sleep(2000);

		WebElement validateMorebutton = driver.findElement(By.xpath("//span[normalize-space(.)=\"Read More\"]"));
		if (validateMorebutton.isDisplayed()) {
			logger.info("More button is visible");
		} else {
			logger.info("More Button not visible");
		}

	}

	@Test
	public void TestReadMoreButtonClickable() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			WebElement discoverMenu = driver.findElement(By.xpath(
					"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
			Actions action = new Actions(driver);
			action.moveToElement(discoverMenu).build().perform();
			WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
			clickoncolleges.click();
			
			Thread.sleep(4000);

			WebElement readMoreButton = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space(.)='Read More']")));

			Assert.assertTrue(readMoreButton.isEnabled(), "'Read More' button is not clickable!");

			readMoreButton.click();

			logger.info("Read More button is clickable and clicked successfully.");

		} catch (Exception e) {
			Assert.fail("Test failed: 'Read More' button is not clickable. " + e.getMessage());
		}
	}
	// Developer kai end sai fix nahi hai

	@Test
	public void verifyLogoRedirectsToHomepage() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Actions action = new Actions(driver);

        
        WebElement discoverMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
        action.moveToElement(discoverMenu).build().perform();

        WebElement collegesLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[@href='/colleges-in-india'])[1]")));
        collegesLink.click();

       
        WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//img[@alt='Collegehai logo'])[2]")));
        logo.click();

       
        String expectedHomePageURL = "https://collegehai-ui-preprod.makunaiglobal.ai/"; // replace with actual homepage URL
        wait.until(ExpectedConditions.urlToBe(expectedHomePageURL));

        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedHomePageURL, "Logo click did not redirect to homepage");
    }
	
	@Test
	public void verifySearchBoxPopup() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);

		try {
		   
		    WebElement discoverMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
		    action.moveToElement(discoverMenu).build().perform();

		   
		    WebElement collegesLink = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		    collegesLink.click();

		
		    Thread.sleep(4000);

		    // Click on the search box / explore button
		    WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//input[@placeholder=\"Search for colleges, exams, courses and more...\"]")));
		    searchBox.click();

		    
		    int retries = 0;
		    WebElement popup = null;
		    while (retries < 3) {
		        try {
		            popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//div[@class='absolute top-[5.2rem] left-1/2 transform -translate-x-1/2 w-full max-w-[56rem] max-h-[65rem] overflow-y-auto hide-scrollbar bg-white z-[1000] p-5 rounded-lg shadow-lg']")));
		            Assert.assertTrue(popup.isDisplayed(), "Popup did not open after clicking the search box");
		            break; 
		        } catch (StaleElementReferenceException se) {
		            Thread.sleep(1000); 
		            retries++;
		        }
		    }
		    if (popup == null || !popup.isDisplayed()) {
		        throw new RuntimeException("Popup did not open due to stale element even after retries");
		    }
		} catch (Exception e) {
		    
		    logger.info("Exception in popup flow: " + e.getMessage());
		    logger.info("PageSource at failure: " + driver.getPageSource());
		    throw e;
		}
	}

	@Test
	public void VerifysearchBarIsVisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
		clickoncolleges.click();
		Thread.sleep(4000);
		WebElement verifySearchBoptionVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//input[@placeholder=\"Search for colleges, exams, courses and more...\"])[1]")));

		if (verifySearchBoptionVisible.isDisplayed()) {
			logger.info("Yes, search bar is visible");
		} else {
			logger.info("No, search bar is not visible");
		}
	}

	@Test
	public void HoverExploreNowButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
		clickoncolleges.click();

		WebElement exploreNowBtn = driver.findElement(By.xpath("//button[normalize-space()='Explore now']"));

		Actions actions = new Actions(driver);

		actions.moveToElement(exploreNowBtn).perform();

		String buttonText = exploreNowBtn.getText();
		logger.info("Hovered over button: " + buttonText);

	}
	
	@Test
	public void ValidateNeedCounselling() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    // Hover into Discover
	    WebElement hoverIntoDiscover = driver.findElement(By.xpath(
	        "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
	    Actions action = new Actions(driver);
	    action.moveToElement(hoverIntoDiscover).build().perform();

	    // Click on Colleges
	    WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
	    clickOnColleges.click();
	    Thread.sleep(4000);

	    // Find Need Counselling button
	    WebElement needCounselling = driver.findElement(By.xpath("//span[@class='hidden lg:block']"));

	    // Validate if it is visible
	    if (needCounselling.isDisplayed()) {
	        logger.info("Need Counselling button is visible.");
	    } else {
	        logger.info("Need Counselling button is NOT visible.");
	    }
	}
	
	@Test
	public void getCurrentUrl() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
			
		
		Thread.sleep(4000);
		
		WebElement hoverIntoDiscover = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[contains(@class,'cursor-pointer') and contains(.,'Discover')]")));
		js.executeScript("arguments[0].dispatchEvent(new MouseEvent('mouseover', {bubbles:true}));", hoverIntoDiscover);

	
		WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		js.executeScript("arguments[0].click();", clickOnColleges);

		
		new WebDriverWait(driver, Duration.ofSeconds(30))
		        .until(ExpectedConditions.urlContains("/colleges-in-india"));

		
		new WebDriverWait(driver, Duration.ofMinutes(1))
		        .until(ExpectedConditions.or(
		                ExpectedConditions.titleContains("Top Colleges in India"),
		                ExpectedConditions.titleContains("Rankings"),
		                ExpectedConditions.titleContains("CollegeHai")
		        ));

		String actualTitle = driver.getTitle();
		logger.info("Current Page Title: " + actualTitle);

		
		boolean titleMatches = actualTitle.contains("Top Colleges in India") ||
		                       actualTitle.contains("Rankings");

		if (titleMatches) {
		    logger.info(" Title Matched Successfully!");
		} else {
		    logger.warn(" Title Not Matched! Found: " + actualTitle);
		}

		
		Assert.assertTrue(titleMatches, "Title validation failed! Found: " + actualTitle);
	}

}


