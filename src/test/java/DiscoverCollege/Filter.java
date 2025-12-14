package DiscoverCollege;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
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

public class Filter extends Launch {

	@Test
	public void validateFilterBoxIsVisible() throws InterruptedException {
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

		js.executeScript("window.scrollBy(0,400)");

		WebElement filterBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//div[contains(@class,'sticky') and contains(@class,'shadow-lg') and contains(@class,'lg:flex')]")));

		Assert.assertTrue(filterBox.isDisplayed(), "Filter Box should be visible on the page");
		logger.info("Filter Box is visible");
	}

	@Test
	public void ValidatefiltertextIsVisible() throws InterruptedException {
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
		js.executeScript("window.scrollBy(0,400)");
		WebElement filterTextElement = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//h3[@class='hidden font-inter text-sm text-gray-500 lg:block']")));

		String actualText = filterTextElement.getText().trim();
		String expectedText = "Filter By";
		Assert.assertEquals(actualText, expectedText, "Filter text does not match!");

	}

	@Test
	public void PrintoptioninfilterBy() throws InterruptedException {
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
		js.executeScript("window.scrollBy(0,400)");
		List<WebElement> filterOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//button[@class='min-w-16 rounded-full border border-gray-300 px-4 py-0.5 font-inter text-sm font-light capitalize text-gray-600 transition duration-200 null hover:bg-gray-50 hover:text-black']")));

		logger.info("Filter By Options:");
		for (WebElement option : filterOptions) {
			logger.info(option.getText().trim());
		}

	}

	@Test
	public void validateAllFilterByOptions() throws InterruptedException {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		    Actions action = new Actions(driver);
		    JavascriptExecutor js = (JavascriptExecutor) driver;

		    try {
		      
		        WebElement discoverMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
		                "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']")));
		        action.moveToElement(discoverMenu).perform();

		        WebElement collegesLink = wait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("(//a[@href='/colleges-in-india'])[1]")));
		        collegesLink.click();

		        
		        Thread.sleep(4000);
		        js.executeScript("window.scrollBy(0,400)");

		        
		        List<WebElement> filterOptions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(
		                "//button[contains(@class,'rounded-full') and contains(@class,'border-gray-300')]")));

		      
		        List<String> actualOptions = new ArrayList<>();
		        for (int i = 0; i < filterOptions.size(); i++) {
		            try {
		                actualOptions.add(filterOptions.get(i).getText().trim());
		            } catch (StaleElementReferenceException e) {
		                
		                filterOptions = driver.findElements(By.xpath(
		                        "//button[contains(@class,'rounded-full') and contains(@class,'border-gray-300')]"));
		                actualOptions.add(filterOptions.get(i).getText().trim());
		            }
		        }

		        logger.info("Filter By Options: " + actualOptions);
		        List<String> expectedOptions = Arrays.asList("State", "City", "Stream", "Course");

		        Assert.assertEquals(actualOptions, expectedOptions, "Filter options do not match expected values!");

		        logger.info(" Filter validation successful.");

		    } catch (StaleElementReferenceException stale) {
		        logger.error(" Stale element encountered — page likely reloaded. Retrying...");
		        Thread.sleep(2000);
		        driver.navigate().refresh();
		        validateAllFilterByOptions(); 
		    } catch (Exception e) {
		        logger.error(" Test case failed while validating filters: " + e.getMessage(), e);
		        throw e;
		    }
	}

	@Test
	public void ClickOneByoneFilteropions() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Hover Discover
		String discoverXpath = "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']";

		WebElement discoverMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(discoverXpath)));
		action.moveToElement(discoverMenu).perform();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(discoverXpath)));

		Thread.sleep(500);

		// Click Colleges
		WebElement collegesLink = wait.until(
		        ExpectedConditions.elementToBeClickable(By.xpath("(//a[@href='/colleges-in-india'])[1]"))
		);
		collegesLink.click();

		wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
		Thread.sleep(1500);
		js.executeScript("window.scrollBy(0,400)");

		// Filters
		String filterXpath = "//button[contains(@class,'rounded-full') and contains(@class,'border-gray-300')]";

		logger.info("Loading filters...");
		List<WebElement> filters = wait.until(
		        ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(filterXpath))
		);

		logger.info("Total filters found → " + filters.size());

		for (int i = 1; i <= filters.size(); i++) {

		    By singleFilter = By.xpath("(" + filterXpath + ")[" + i + "]");

		    for (int retry = 1; retry <= 3; retry++) {
		        try {
		            WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(singleFilter));

		            js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);
		            wait.until(ExpectedConditions.elementToBeClickable(option)).click();

		            logger.info("Clicked Filter " + i + " → " + option.getText());
		            Thread.sleep(600);
		            break;

		        } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
		            logger.warn("Retrying click on index " + i + " attempt " + retry);
		            Thread.sleep(400);
		        }
		    }
		}

		logger.info("All filters processed successfully!");
	}


	@Test
	public void validateNoDataFoundForEachFilter() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(1000);

		
		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(4000);

		
		js.executeScript("window.scrollBy(0, 400)");
		Thread.sleep(1000);

		WebElement clcikonthefilterbutton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space(.)=\"state\"]")));
		clcikonthefilterbutton.click();
		Thread.sleep(3000);

		WebElement validateStatesIsvisible = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[@class=\"sticky top-0 bg-white px-4 pb-2 pt-4\"]")));
		if (validateStatesIsvisible.isDisplayed()) {
			logger.info("States Name is visible");
		} else {
			logger.info("States Name is not visible");
		}
		logger.info("Starting unusual data validation for all filters...");

	}

	@Test
	public void ValidateAfterClickinputFieldisVisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(1000);

		
		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(4000);

		
		js.executeScript("window.scrollBy(0, 400)");
		Thread.sleep(1000);

		WebElement clcikonthefilterbutton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space(.)=\"state\"]")));
		clcikonthefilterbutton.click();
		Thread.sleep(3000);
		WebElement validatesearchfield = wait.until(
				ExpectedConditions.elementToBeClickable((By.xpath("(//input[@placeholder=\"Find State\"])[2]"))));
		if (validatesearchfield.isDisplayed()) {
			logger.info("Search field is visible");
		} else {
			logger.info("Search Field is not visible");
		}

	}

	@Test
	public void EnterintothesearchField() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		
		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(1000);

		// Step 2️⃣ Click on Colleges link
		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(4000);

		// Step 3️⃣ Scroll down to make filters visible
		js.executeScript("window.scrollBy(0, 400)");
		Thread.sleep(1000);
		WebElement clcikonthefilterbutton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space(.)=\"state\"]")));
		clcikonthefilterbutton.click();
		Thread.sleep(3000);
		WebElement validatesearchfield = wait.until(
				ExpectedConditions.elementToBeClickable((By.xpath("(//input[@placeholder=\"Find State\"])[2]"))));
		
		validatesearchfield.click();

		
		validatesearchfield.sendKeys("saurabh");

		
		validatesearchfield.sendKeys(Keys.ENTER);

		WebElement validatenNoDatafounf = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//p[@class=\"mt-1 text-center text-sm text-red-500\"])[2]")));
		if (validatenNoDatafounf.isDisplayed()) {
			logger.info("No Data found message is visible");
		} else {
			logger.info("Test case failed Because No Data Found message is visible");
		}
	}

	@Test
	public void validateClearButtonRemovesNoDataMessage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement discoverMenu = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		action.moveToElement(discoverMenu).build().perform();
		Thread.sleep(1000);

		WebElement collegesLink = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		collegesLink.click();
		Thread.sleep(4000);

		js.executeScript("window.scrollBy(0, 400)");
		Thread.sleep(1000);

		WebElement filterButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='state']")));
		filterButton.click();
		Thread.sleep(2000);

		WebElement searchField = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@placeholder='Find State'])[2]")));
		searchField.click();
		searchField.sendKeys("saurabh");
		searchField.sendKeys(Keys.ENTER);
		Thread.sleep(1000);

		
		WebElement noDataMessage = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("(//p[@class='mt-1 text-center text-sm text-red-500'])[2]")));
		Assert.assertTrue(noDataMessage.isDisplayed(),
				" 'No Data Found' message should be visible after entering unusual data.");

		
		WebElement clearButton = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//button[@class='rounded bg-gray-200 px-4 py-1 text-sm hover:bg-gray-300'])[2]")));
		clearButton.click();
		Thread.sleep(1000);

		
		List<WebElement> noDataAfterClear = driver
				.findElements(By.xpath("(//p[@class='mt-1 text-center text-sm text-red-500'])[2]"));

		if (noDataAfterClear.isEmpty() || !noDataAfterClear.get(0).isDisplayed()) {
			logger.info(" 'No Data Found' message removed after clicking Clear.");
		} else {
			Assert.fail(" 'No Data Found' message is still visible after clicking Clear.");
		}
	}

}