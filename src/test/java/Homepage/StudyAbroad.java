package Homepage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class StudyAbroad extends Launch {

	@Test
	public void validateStudyAbroad() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		
		jse.executeScript("window.scrollBy(0, 1200);");
		logger.info("Scrolled down the page to locate the Study Abroad heading.");

		
		By studyHeading = By.xpath("//h2[contains(@class,'text-primary') and contains(normalize-space(.), 'Study Abroad')]");

		try {
		   
		    WebElement headingElement = wait.until(ExpectedConditions.visibilityOfElementLocated(studyHeading));
		    logger.info(" Text is visible: " + headingElement.getText());
		} catch (TimeoutException e) {
		    logger.error(" Study Abroad heading not visible after waiting.", e);
		    Assert.fail("Study Abroad heading not visible within timeout.");
		} catch (NoSuchElementException e) {
		    logger.error(" Study Abroad heading not found in the DOM.", e);
		    Assert.fail("Study Abroad heading not found in the DOM.");
		}
	}

	@Test
	public void validaterightbuttonWorking() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		// Wait until the element is visible
		WebElement scrollToElement = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space(.)='Study Abroad']"))
		);

		// Scroll into view (block: 'center' ensures it's centered)
		jse.executeScript("arguments[0].scrollIntoView(true);", scrollToElement);

		// Optional: small wait to let the browser layout settle
		Thread.sleep(500); 
		List<WebElement> clickonRightButton = driver
				.findElements(By.xpath("(//button[@class='absolute -right-10 top-1/2 z-10 hidden -translate-y-1/2 rounded-full bg-white p-2 shadow-md transition-opacity hover:bg-gray-100 lg:block opacity-100'])[2]"));

		Assert.assertTrue(clickonRightButton.size() > 0, "Right arrow button not found!");

		WebElement rightButton = clickonRightButton.get(0);

		

		for (int i = 0; i < 4; i++) {
			rightButton.click();
			Thread.sleep(1000); // wait for the slide/animation to happen

		}

	}

	@Test
	public void validateRightorLeftButtonworking() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		jse.executeScript("window.scrollBy(0, 1200);");
		Thread.sleep(2000);

		List<WebElement> clickonRightButton = driver
				.findElements(By.xpath("//button[@class='z-10 ml-2 hidden rounded-full border bg-white p-2 shadow-md sm:block']"));

		Assert.assertTrue(clickonRightButton.size() > 0, "Right arrow button not found!");

		WebElement rightButton = clickonRightButton.get(0);

		for (int i = 0; i < 5; i++) {
			rightButton.click();
			Thread.sleep(1000);
		}

		List<WebElement> leftButton = driver.findElements(By.xpath("(//img[contains(@alt,'left-arrow')])[4]"));
		Assert.assertTrue(leftButton.size() > 0, "Left arrow button not found!");

		WebElement clickonLeft = leftButton.get(0);
		for (int j = 0; j <= 4; j++) {
			clickonLeft.click();
			Thread.sleep(1000);

		}

	}

	@Test
	public void ClickonAlltheCountry() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		jse.executeScript("window.scrollBy(0, 1200);");
		Thread.sleep(2000);

		List<WebElement> clickoncountry = driver.findElements(By.xpath(
				"//a[@class=\"line-clamp-2 font-sans text-sm font-medium leading-4 tracking-tighter text-white lg:text-base lg:leading-5\"]"));
		logger.info("Total size :" + clickoncountry.size());

		for (WebElement country : clickoncountry) {
			String cityName = country.getText(); // Get visible city name
			String cityUrl = country.getAttribute("href"); // Get the URL
			logger.info("City: " + cityName + " | URL: " + cityUrl);
		}

	}
	
	
	
	@Test
	public void verifyAllCountryUrlsOpenAtOnce() throws InterruptedException {
		
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    jse.executeScript("window.scrollBy(0, 1200);");
	    Thread.sleep(2000);

	    // Find all country/city links
	    List<WebElement> countries = driver.findElements(By.xpath(
	        "//a[@class='line-clamp-2 font-sans text-sm font-medium leading-4 tracking-tighter text-white lg:text-base lg:leading-5']"
	    ));
	    logger.info("Total countries/cities found: " + countries.size());

	    String mainWindow = driver.getWindowHandle();
	    Actions actions = new Actions(driver);

	   
	    for (WebElement country : countries) {
	        actions.keyDown(Keys.CONTROL).click(country).keyUp(Keys.CONTROL).build().perform();
	    }

	   
	    Set<String> allWindows = driver.getWindowHandles();
	    allWindows.remove(mainWindow);

	    // Iterate through all child tabs
	    for (String window : allWindows) {
	        driver.switchTo().window(window);

	        // Wait for page to fully load
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
	                .executeScript("return document.readyState").equals("complete"));

	        String actualUrl = driver.getCurrentUrl();
	        String pageTitle = driver.getTitle();

	        logger.info("URL opened: " + actualUrl + " | Title: " + pageTitle);

	        
	        List<WebElement> errorPage = driver.findElements(By.xpath("//h1[normalize-space(.)='Someone is so lost 😉...']"));
	        Assert.assertTrue(errorPage.isEmpty(), "404 Page Found for URL: " + actualUrl);

	        driver.close();
	    }

	    
	    driver.switchTo().window(mainWindow);
	}
	
	
	
	@Test
	public void MatchAllCityUrlsWithNavigation() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		js.executeScript("window.scrollBy(0, 1200)");
		Thread.sleep(1500);

		List<WebElement> cityLinks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
		    By.xpath("//a[@class='line-clamp-2 font-sans text-sm font-medium leading-4 tracking-tighter text-white lg:text-base lg:leading-5']")
		));

		logger.info(" Total city links found: " + cityLinks.size());

	
		Set<String> uniqueUrls = new LinkedHashSet<>();
		for (WebElement link : cityLinks) {
		    try {
		        String href = link.getAttribute("href");
		        if (href != null && !href.trim().isEmpty()) {
		            uniqueUrls.add(href.trim());
		        }
		    } catch (StaleElementReferenceException e) {
		        
		    }
		}

		logger.info(" Unique URLs to validate: " + uniqueUrls.size());

		
		for (String url : uniqueUrls) {
		    js.executeScript("window.open(arguments[0], '_blank');", url);
		    Thread.sleep(800);
		}

		logger.info("✅ All tabs opened successfully.");

	
		List<String> allTabs = new ArrayList<>(driver.getWindowHandles());
		logger.info("🪟 Total tabs opened: " + allTabs.size());

		
		int count = 1;
		for (String tab : allTabs) {
		    driver.switchTo().window(tab);
		    try {
		        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
		        Thread.sleep(1000);

		        String currentUrl = driver.getCurrentUrl();
		        String pageTitle = driver.getTitle();
		        String pageSource = driver.getPageSource().toLowerCase();

		        boolean is404 = pageSource.contains("404") || pageTitle.toLowerCase().contains("not found");

		        if (is404) {
		            logger.info("❌ [FAILED] " + currentUrl + " (404 or Not Found)");
		        } else {
		            logger.info("✅ [" + count + "] OK: " + currentUrl);
		        }
		    } catch (Exception e) {
		        logger.info("⚠️ Error while validating tab " + count + ": " + e.getMessage());
		    }
		    count++;
		}

		
		for (int i = allTabs.size() - 1; i > 0; i--) {
		    driver.switchTo().window(allTabs.get(i));
		    driver.close();
		}

		
		driver.switchTo().window(allTabs.get(0));

		logger.info(" Validation complete – All footer links checked!");
	}

}
