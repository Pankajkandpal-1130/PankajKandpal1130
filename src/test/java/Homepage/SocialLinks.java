package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class SocialLinks extends Launch {

	@Test
	public void Clickonfacebook() {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		WebElement fbLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on Facebook']")));

		fbLogo.click();

		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);
		}

		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();

		logger.info("Current URL: " + actualUrl);
		logger.info("Current Title: " + actualTitle);

		String expectedUrl = "https://www.facebook.com/people/CollegeHaicom/61569045170070/#";
		String expectedTitle = "CollegeHai.com | Facebook";

		Assert.assertEquals(actualUrl, expectedUrl, "Facebook URL does not match!");

		Assert.assertEquals(actualTitle, expectedTitle, "Facebook Title does not match!");
	}

	@Test
	public void Clickoninstagram() {
		try {

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			WebElement instagram = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on Instagram']")));
			Assert.assertTrue(instagram.isDisplayed(), "Instagram icon is not visible on the page");

			instagram = wait.until(ExpectedConditions.elementToBeClickable(instagram));
			Assert.assertTrue(instagram.isEnabled(), "Instagram icon is not clickable");

			System.out.println("Instagram icon is visible and clickable.");

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}

	}

	@Test
	public void ClickonYouTube() throws InterruptedException {

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		
		WebElement youtubeLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
		        "//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on YouTube']")));
		youtubeLogo.click();

		
		for (String handle : driver.getWindowHandles()) {
		    driver.switchTo().window(handle);
		}

		
		wait.until(ExpectedConditions.urlContains("youtube.com"));
		wait.until(ExpectedConditions.titleContains("CollegeHai"));

		
		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();

		logger.info("Current URL: " + actualUrl);
		logger.info("Current Title: " + actualTitle);

		
		String expectedUrl = "https://www.youtube.com/@collegehai";
		String expectedTitle = "CollegeHai - YouTube";

		
		Assert.assertTrue(actualUrl.contains(expectedUrl),
		        "YouTube URL does not match or not fully loaded! Expected to contain: " + expectedUrl);

		Assert.assertEquals(actualTitle, expectedTitle,
		        "YouTube Title does not match!");
	}

	@Test
	public void Clickonxcom() {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement xLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
		    "//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on Twitter']"
		)));

		
		xLogo.click();

		
		for (String handle : driver.getWindowHandles()) {
		    driver.switchTo().window(handle);
		}

		
		wait.until(ExpectedConditions.urlContains("x.com"));

		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();

		logger.info("✅ Current URL: " + actualUrl);
		logger.info("✅ Current Title: " + actualTitle);

		
		boolean isExpectedUrl = actualUrl.contains("x.com/collegehaiindia") || actualUrl.contains("x.com/i/flow/login");

		Assert.assertTrue(isExpectedUrl,
		        "❌ X URL does not contain expected profile fragment or redirects to login.");

		
		if (actualUrl.contains("x.com/collegehaiindia")) {
		    logger.info(" X.com profile link verified successfully.");
		} else if (actualUrl.contains("x.com/i/flow/login")) {
		    logger.warn(" Redirected to X.com login page – likely due to headless or unauthenticated session.");
		} else {
		    logger.error(" Unexpected X.com redirect URL detected: " + actualUrl);
		}
		
	}

	@Test
	public void Linkedin() {

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement fbLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on LinkedIn']")));
		
		fbLogo.click();

		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);
		}

		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();

		logger.info("Current URL: " + actualUrl);
		logger.info("Current Title: " + actualTitle);

		String expectedUrl = "https://www.linkedin.com/company/collegehai";
		String expectedTitle = "CollegeHai | LinkedIn";

		Assert.assertEquals(actualUrl, expectedUrl, "Linkedin  URL does not match!");

		Assert.assertEquals(actualTitle, expectedTitle, "Linkedin Title does not match!");
	}

	@Test
	public void Facebookbuttonbacknavigationcheck() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement fbLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on Facebook']")));

		fbLogo.click();

		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);
		}

		WebDriverWait fbWait = new WebDriverWait(driver, Duration.ofMinutes(2));
		fbWait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));

		Thread.sleep(2000);

		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();

		logger.info("Current URL: " + actualUrl);
		logger.info("Current Title: " + actualTitle);

		String expectedUrl = "https://www.facebook.com/people/CollegeHaicom/61569045170070/#";
		String expectedTitle = "CollegeHai.com | Facebook";

		Assert.assertEquals(actualUrl, expectedUrl, "Facebook URL does not match!");
		Assert.assertEquals(actualTitle, expectedTitle, "Facebook Title does not match!");

		driver.navigate().back();
	}

	@Test
	public void WhetherTheUserReturnsToCollegeHaiAfterComingFromInstagram() throws InterruptedException {

		 try {
		        JavascriptExecutor jse = (JavascriptExecutor) driver;
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		        // Scroll multiple times to ensure footer loads
		        boolean found = false;
		        for (int i = 0; i < 5; i++) {
		            jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		            Thread.sleep(2000);
		            List<WebElement> instaIcons = driver.findElements(
		                By.xpath("(//img[@alt=\"Visit CollegeHai on Instagram\"])[2]"));
		            if (!instaIcons.isEmpty()) {
		                found = true;
		                break;
		            }
		        }

		        Assert.assertTrue(found, "Instagram icon not found after multiple scrolls");

		        // Wait until clickable and click
		        WebElement instaLogo = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("(//img[@alt=\"Visit CollegeHai on Instagram\"])[2]")));

		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", instaLogo);
		        Thread.sleep(1000);

		        Assert.assertTrue(instaLogo.isDisplayed(), "Instagram icon not visible");
		        Assert.assertTrue(instaLogo.isEnabled(), "Instagram icon not clickable");

		        instaLogo.click();

		        // Switch to new tab
		        for (String handle : driver.getWindowHandles()) {
		            driver.switchTo().window(handle);
		        }

		        // Wait for Instagram page to load completely
		        WebDriverWait instaWait = new WebDriverWait(driver, Duration.ofSeconds(30));
		        instaWait.until(webDriver -> ((JavascriptExecutor) webDriver)
		                .executeScript("return document.readyState").equals("complete"));

		        // Go back to the main page
		        driver.navigate().back();

		        // Wait until main page fully loads again
		        WebDriverWait waitBack = new WebDriverWait(driver, Duration.ofSeconds(30));
		        waitBack.until(webDriver -> ((JavascriptExecutor) webDriver)
		                .executeScript("return document.readyState").equals("complete"));

		        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

		        // Verify "Follow us on :" text
		        WebElement followUs = waitBack.until(ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//span[normalize-space(text())='Follow us on :']")));

		        Assert.assertTrue(followUs.isDisplayed(), "Failed to navigate back to the original page");
		        System.out.println("Navigated to Instagram and back successfully.");

		    } catch (Exception e) {
		        e.printStackTrace();
		        Assert.fail("Test failed due to exception: " + e.getMessage());
		    }
	}
		

	@Test
	public void VerifyReturnToCollegeHaiAfterYouTubeClick() throws InterruptedException {
		
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement youtubeLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on YouTube']")));
		youtubeLogo.click();

		Thread.sleep(3000);

		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();

		logger.info("YouTube URL: " + actualUrl);
		logger.info("YouTube Title: " + actualTitle);

		String expectedUrl = "https://www.youtube.com/@collegehai";
		String expectedTitle = "CollegeHai - YouTube";
		Assert.assertEquals(actualUrl, expectedUrl, "YouTube URL does not match!");
		Assert.assertEquals(actualTitle, expectedTitle, "YouTube Title does not match!");

		driver.navigate().back();
		Thread.sleep(2000);

		String backUrl = driver.getCurrentUrl();
		String backTitle = driver.getTitle();
		logger.info("Returned to CollegeHai URL: " + backUrl);
		logger.info("Returned to CollegeHai Title: " + backTitle);

		Assert.assertTrue(backUrl.contains("collegehai"), "Did not return to CollegeHai page correctly");
	}

	@Test
	public void VerifyReturnToCollegeHaiAfterClickingXcom() throws InterruptedException {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		try {
		    // Hide overlays/popups
		    jse.executeScript(
		        "document.querySelectorAll('div[style*=\"position: fixed\"], div[class*=\"overlay\"], div[id*=\"popup\"]').forEach(e=>e.style.display='none');"
		    );

		    // Scroll to footer for visibility
		    jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");

		    // Correct XPath for parent <a> tag
		    By twitterLinkLocator = By.xpath("(//a[@aria-label='Visit CollegeHai on Twitter'])[2]");
		    WebElement twitterLink = null;
		    int retries = 0;

		    while (twitterLink == null && retries < 3) {
		        try {
		            twitterLink = wait.until(ExpectedConditions.elementToBeClickable(twitterLinkLocator));
		        } catch (TimeoutException te) {
		            logger.warn("Twitter/X.com link not clickable at attempt #" + retries);
		            Thread.sleep(2000);
		            // Try scroll again in case page changed
		            jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		        }
		        retries++;
		    }
		    if (twitterLink == null) {
		        logger.error("Twitter/X.com link not clickable even after retries! PageSource: " + driver.getPageSource());
		        throw new RuntimeException("Twitter/X.com link not clickable even after retries!");
		    }
		    // Click the link (parent <a>, more robust than <img>)
		    twitterLink.click();

		    // Switch to new tab
		    String originalWindow = driver.getWindowHandle();
		    for (String handle : driver.getWindowHandles()) {
		        if (!handle.equals(originalWindow)) {
		            driver.switchTo().window(handle);
		            break;
		        }
		    }

		    // Wait for correct X.com profile page
		    wait.until(ExpectedConditions.urlContains("x.com/collegehaiindia"));

		    String actualUrl = driver.getCurrentUrl();
		    String actualTitle = driver.getTitle();
		    logger.info("X.com URL: " + actualUrl);
		    logger.info("X.com Title: " + actualTitle);

		    Assert.assertTrue(actualUrl.contains("x.com/collegehaiindia"),
		        "X.com URL does not contain the CollegeHai profile path!");

		    logger.info("X.com page title (may vary by session): " + actualTitle);

		} finally {
		    // Close X.com tab and return to original tab
		    String originalWindow = driver.getWindowHandle();
		    for (String handle : driver.getWindowHandles()) {
		        if (!handle.equals(originalWindow)) {
		            driver.switchTo().window(handle);
		            driver.close();
		        }
		    }
		    driver.switchTo().window(originalWindow);

		    wait.until(ExpectedConditions.urlContains("collegehai"));
		    logger.info("Returned to CollegeHai URL: " + driver.getCurrentUrl());
		    logger.info("Returned to CollegeHai Title: " + driver.getTitle());
		}
	}

	@Test
	public void WhetherTheUserReturnsToCollegeHaiAfterComingFromLinkedin() throws InterruptedException {

		JavascriptExecutor jse = (JavascriptExecutor) driver;
	   
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    String mainWindow = driver.getWindowHandle();

	    WebElement linkedinLogo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
	            "//div[@class='hidden md:flex gap-4 items-center w-full justify-between']//img[@alt='Visit CollegeHai on LinkedIn']")));

	    linkedinLogo.click();

	    Thread.sleep(3000);

	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(mainWindow)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }

	    String actualUrl = driver.getCurrentUrl();
	    String actualTitle = driver.getTitle();

	    System.out.println("Current URL: " + actualUrl);
	    System.out.println("Current Title: " + actualTitle);

	    String expectedUrl = "https://www.linkedin.com/company/collegehai";
	    String expectedTitle = "CollegeHai | LinkedIn";

	    Assert.assertEquals(actualUrl, expectedUrl, "Linkedin URL does not match!");
	    Assert.assertEquals(actualTitle, expectedTitle, "Linkedin Title does not match!");

	    
	    driver.switchTo().window(mainWindow);
	}
}