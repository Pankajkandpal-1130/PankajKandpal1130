package Homepage;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class VerifyFooterUrl extends Launch {

	@Test
	public void VerifyFooterLinksCountAndText() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement targetElement = driver
				.findElement(By.xpath("//div[normalize-space(text())=\"Top IIMs\"]"));

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		
		List<WebElement> footerLinks = driver
				.findElements(By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));

		
		logger.info("Total footer links found: " + footerLinks.size());
		Assert.assertTrue(footerLinks.size() > 0, "No footer links found!");

		// Print all footer link texts
		for (WebElement link : footerLinks) {
			logger.info("Footer Link Text: " + link.getText());
		}
	}

	@Test
	public void VerifyAlltheFooterUrlopen() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement targetElement = driver
				.findElement(By.xpath("//div[normalize-space(text())=\"Top IIMs\"]"));

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		// Get total links count
		List<WebElement> footerLinks = driver
				.findElements(By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));
		logger.info("Total footer links found: " + footerLinks.size());

		String parentWindow = driver.getWindowHandle();

		for (int i = 0; i < footerLinks.size(); i++) {
			// Re-fetch footer links fresh every iteration (avoid stale elements)
			footerLinks = driver.findElements(By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']"));
			WebElement link = footerLinks.get(i);

			String linkText = link.getText();
			logger.info("Trying to click: " + linkText);

			try {
				// Open link in new tab using JS
				jse.executeScript("window.open(arguments[0].href, '_blank');",
						link.findElement(By.xpath("./ancestor::a")));
			} catch (Exception e) {
				logger.error(" Failed to open with href, fallback JS click for: " + linkText);
				jse.executeScript("arguments[0].click();", link);
			}

			// Switch to new tab
			for (String handle : driver.getWindowHandles()) {
				if (!handle.equals(parentWindow)) {
					driver.switchTo().window(handle);
					break;
				}
			}

			// Print current URL and Title
			logger.info(" Opened: " + driver.getCurrentUrl());
			logger.info("Page Title: " + driver.getTitle());

			// Close new tab and go back to parent
			driver.close();
			driver.switchTo().window(parentWindow);

			jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
			Thread.sleep(500);
		}

	}

	@Test
	public void VerifyAllTheFooterlinkMatched() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement targetElement = driver.findElement(By.xpath("//div[normalize-space(text())='Top IIMs']"));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center' });", targetElement);
		Thread.sleep(1000); 

		String baseUrl = "https://collegehai-ui-preprod.makunaiglobal.ai";

		
		List<String> expectedUrls = Arrays.asList(
		    baseUrl + "/colleges/iim-ahmedabad/college-info",
		    baseUrl + "/colleges/iim-bangalore/college-info",
		    baseUrl + "/colleges/iim-indore/college-info",
		    baseUrl + "/colleges/iim-calcutta/college-info",
		    baseUrl + "/colleges/iim-kozhikode/college-info",
		    baseUrl + "/colleges/iim-mumbai/college-info",
		    baseUrl + "/colleges/iim-rohtak/college-info",
		    baseUrl + "/colleges/iim-jammu/college-info",
		    baseUrl + "/colleges/iim-kashipur/college-info",
		    baseUrl + "/colleges/iim-lucknow/college-info",
		    baseUrl + "/colleges/iim-visakhapatnam/college-info",
		    baseUrl + "/colleges/iim-raipur/college-info",
		    baseUrl + "/colleges/iim-ranchi/college-info",
		    baseUrl + "/colleges/iim-sambalpur/college-info",
		    baseUrl + "/colleges/iim-shillong/college-info",
		    baseUrl + "/colleges/iim-sirmaur/college-info",
		    baseUrl + "/colleges/iim-tiruchirappalli/college-info",
		    baseUrl + "/colleges/iim-nagpur/college-info",
		    baseUrl + "/colleges/iim-amritsar/college-info",
		    baseUrl + "/colleges/iim-udaipur/college-info",
		    baseUrl + "/colleges/iim-bodh-gaya/college-info",
		    baseUrl + "/colleges/iit-madras/college-info",
		    baseUrl + "/colleges/iit-delhi/college-info",
		    baseUrl + "/colleges/iit-bombay/college-info",
		    baseUrl + "/colleges/iit-kharagpur/college-info",
		    baseUrl + "/colleges/iit-kanpur/college-info",
		    baseUrl + "/colleges/iit-roorkee/college-info",
		    baseUrl + "/colleges/iit-guwahati/college-info",
		    baseUrl + "/colleges/iit-hyderabad/college-info",
		    baseUrl + "/colleges/iit-bhu/college-info",
		    baseUrl + "/colleges/iit-indore/college-info",
		    baseUrl + "/colleges/iit-tirupati/college-info",
		    baseUrl + "/mba-colleges-in-bangalore",
		    baseUrl + "/mba-colleges-in-hyderabad",
		    baseUrl + "/mba-colleges-in-mumbai",
		    baseUrl + "/mba-colleges-in-pune",
		    baseUrl + "/mba-colleges-in-ahmedabad",
		    baseUrl + "/mba-colleges-in-chennai",
		    baseUrl + "/mba-colleges-in-indore",
		    baseUrl + "/mba-colleges-in-coimbatore",
		    baseUrl + "/mba-colleges-in-noida",
		    baseUrl + "/mba-colleges-in-ghaziabad",
		    baseUrl + "/mba-colleges-in-chandigarh",
		    baseUrl + "/mba-colleges-in-delhi",
		    baseUrl + "/mba-colleges-in-kerala",
		    baseUrl + "/mba-colleges-in-gujarat",
		    baseUrl + "/mba-colleges-in-maharashtra",
		    baseUrl + "/mba-colleges-in-odisha",
		    baseUrl + "/mba-colleges-in-uttar-pradesh",
		    baseUrl + "/mba-colleges-in-bihar",
		    baseUrl + "/mba-colleges-in-karnataka",
		    baseUrl + "/mba-colleges-in-madhya-pradesh",
		    baseUrl + "/mba-colleges-in-uttarakhand",
		    baseUrl + "/mba-colleges-in-haryana",
		    baseUrl + "/colleges-in-usa",
		    baseUrl + "/colleges-in-united-kingdom",
		    baseUrl + "/colleges-in-canada",
		    baseUrl + "/colleges-in-australia",
		    baseUrl + "/colleges-in-germany",
		    baseUrl + "/exams/cat/exam-info",
		    baseUrl + "/exams/xat/exam-info",
		    baseUrl + "/exams/gate-exam/exam-info",
		    baseUrl + "/exams/clat/exam-info"
		);

		
		List<WebElement> footerLinks = driver.findElements(
		    By.xpath("//span[@class='text-[13px] text-black hover:underline leading-[15.15px] block']/ancestor::a")
		);

		logger.info("Total footer links found: " + footerLinks.size());
		String parentWindow = driver.getWindowHandle();

	
		for (WebElement link : footerLinks) {
		    String linkText = link.getText();
		    logger.info("Validating link: " + linkText);

		
		    jse.executeScript("window.open(arguments[0], '_blank');", link.getAttribute("href"));

		 
		    for (String handle : driver.getWindowHandles()) {
		        if (!handle.equals(parentWindow)) {
		            driver.switchTo().window(handle);
		            break;
		        }
		    }

		    String actualUrl = driver.getCurrentUrl();
		    logger.info("Opened URL: " + actualUrl);

		    if (expectedUrls.contains(actualUrl)) {
		        logger.info(" MATCHED: " + actualUrl);
		    } else {
		        logger.warn(" Not MATCHED: " + actualUrl);
		    }

		  
		    driver.close();
		    driver.switchTo().window(parentWindow);
		}
	}

}
