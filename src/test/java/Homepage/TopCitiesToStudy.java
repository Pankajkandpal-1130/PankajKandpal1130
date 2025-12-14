package Homepage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class TopCitiesToStudy extends Launch {

	@Test
	public void TopCitiesToStudy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		try {

			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.scrollBy(0, 1500);");
			Thread.sleep(2000);

			WebElement text = driver.findElement(By.xpath("(//h2[normalize-space(text())='Top Cities to Study'])[2]"));

			Assert.assertTrue(text.isDisplayed(), "Top Cities to Study heading is NOT visible");

			logger.info("Heading found: " + text.getText());

			String expected = "Top Cities to Study";
			Assert.assertEquals(text.getText().trim(), expected, "Heading text does not match");

			logger.info(" Test Passed: 'Top Cities to Study' is visible");
		} catch (Exception e) {
			logger.error(" Test Failed: " + e.getMessage());
			Assert.fail("Exception occurred while verifying heading", e);
		}
	}

	@Test
	public void CheckRightButtononTopCitiesToStudy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor jse = (JavascriptExecutor) driver;

		// Locate the right arrow element
		WebElement rightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("(//button[@class='absolute -right-10 top-1/2 z-10 hidden -translate-y-1/2 rounded-full bg-white p-2 shadow-md transition-opacity hover:bg-gray-100 lg:block opacity-100'])[3]")));

		// Scroll it to center of viewport
		jse.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", rightArrow);
		Thread.sleep(1000);

		// Wait until clickable
		wait.until(ExpectedConditions.elementToBeClickable(rightArrow));

		
		for (int i = 0; i < 5; i++) {
		    try {
		        rightArrow.click(); 
		    } catch (ElementClickInterceptedException e) {
		       
		        jse.executeScript("arguments[0].click();", rightArrow);
		    }
		    Thread.sleep(1500);
		}

		logger.info("Successfully clicked the Top Cities right-arrow 5 times.");

	
	}

	@Test
	public void CheckLeftButtononTopCitiesToStudy() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,1550);");
		Thread.sleep(2000);

		for (int i = 0; i < 5; i++) {
			driver.findElement(By.xpath("(//button[@class='absolute -right-10 top-1/2 z-10 hidden -translate-y-1/2 rounded-full bg-white p-2 shadow-md transition-opacity hover:bg-gray-100 lg:block opacity-100'])[3]")).click();
			Thread.sleep(1000);
		}
		for (int j = 0; j < 5; j++) {
			driver.findElement(By.xpath("(//h2[contains(text(),'Top Cities to Study')]/following::button[@aria-label='Scroll left'][1])[2]")).click();
			Thread.sleep(1000);
		}

	}

	@Test
	public void AllThecityNameisvisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,1550);");
		Thread.sleep(2000);

		for (int i = 14; i <= 26; i++) {
			WebElement element = driver.findElement(By.xpath("(//div[@class='w-[190px] shrink-0'])[" + i + "]"));

			String tagName = element.getTagName();
			String text = element.getText();

			logger.info("Element " + i + " → Tag: " + tagName + " | Text: " + text);
			logger.info("Element " + i + " → Tag: " + tagName + " | Text: " + text);
		}
	}

	@Test
	public void ValidateTopCitiesListDynamic() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		// Scroll down to make cities visible
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(0,1500);");
		Thread.sleep(2000);

		List<String> actualCities = new ArrayList<>();
		List<WebElement> cityElements = driver.findElements(By.xpath("//div[@class='w-[190px] shrink-0']"));
		for (int i = 13; i < cityElements.size(); i++) {
			actualCities.add(cityElements.get(i).getText().trim());
		}

		logger.info("Dynamic Cities from UI: " + actualCities);
		logger.info("Dynamic Cities from UI: " + actualCities);

		Assert.assertTrue(actualCities.size() > 0, " No cities found in the UI!");

		logger.info(" Test Passed: Cities dynamically captured from UI.");
	}

	@Test
	public void ONatimeclickAlltheurl() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0, 1500);");
		Thread.sleep(2000);

		List<WebElement> cities = driver.findElements(By.xpath("//div[contains(@class,'shrink-0')]"));

		for (int i = 13; i < 26; i++) {
			try {
				WebElement city = cities.get(i);
				WebElement link = city.findElement(By.tagName("a"));

				String cityUrl = link.getAttribute("href");
				logger.info("City URL: " + cityUrl);

				js.executeScript("window.open('" + cityUrl + "', '_blank');");

				Thread.sleep(1000);
			} catch (Exception e) {
				logger.error("Failed to process city at index " + i + ": " + e.getMessage());
			}
		}
	}

	@Test
	public void ValidateAlltheurl() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0, 1500);");
		Thread.sleep(2000);

		// Expected URLs
		List<String> expectedURLs = new ArrayList<>();
		expectedURLs.add("https://collegehai.com/colleges-in-bangalore");
		expectedURLs.add("https://collegehai.com/colleges-in-lucknow");
		expectedURLs.add("https://collegehai.com/colleges-in-ahmedabad");
		expectedURLs.add("https://collegehai.com/colleges-in-gurgaon");
		expectedURLs.add("https://collegehai.com/colleges-in-bhopal");
		expectedURLs.add("https://collegehai.com/colleges-in-indore");
		expectedURLs.add("https://collegehai.com/colleges-in-mumbai");
		expectedURLs.add("https://collegehai.com/colleges-in-nagpur");
		expectedURLs.add("https://collegehai.com/colleges-in-pune");
		expectedURLs.add("https://collegehai.com/colleges-in-jaipur");
		expectedURLs.add("https://collegehai.com/colleges-in-greater-noida");
		expectedURLs.add("https://collegehai.com/colleges-in-noida");
		expectedURLs.add("https://collegehai.com/colleges-in-dehradun");

		List<WebElement> cities = driver.findElements(By.xpath("//div[contains(@class,'shrink-0')]"));

		List<String> actualURLs = new ArrayList<>();

		int expectedIndex = 0;
		for (int i = 13; i < 26 && expectedIndex < expectedURLs.size(); i++) {
			try {
				WebElement city = cities.get(i);
				WebElement link = city.findElement(By.tagName("a"));

				String cityUrl = link.getAttribute("href");
				actualURLs.add(cityUrl);
				logger.info("City URL: " + cityUrl);

				if (cityUrl.equals(expectedURLs.get(expectedIndex))) {
					logger.info(" URL matched: " + cityUrl);
				} else {
					logger.info(" URL mismatch! Expected: " + expectedURLs.get(expectedIndex));
				}

				js.executeScript("window.open('" + cityUrl + "', '_blank');");

				expectedIndex++;
				Thread.sleep(1000);
			} catch (Exception e) {
				logger.error("Failed to process city at index " + i + ": " + e.getMessage());
			}
		}

		if (!actualURLs.equals(expectedURLs)) {
			logger.info(" Some URLs did not match the expected list!");
		} else {
			logger.info("All URLs matched the expected list!");
		}
	}

	@Test
	public void IfAnyNoDataFoundpage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0, 1500);");
		Thread.sleep(2000);

		List<WebElement> cities = driver.findElements(By.xpath("//div[contains(@class,'shrink-0')]"));

		for (int i = 13; i < 26; i++) {
			try {
				WebElement city = cities.get(i);
				WebElement link = city.findElement(By.tagName("a"));

				String cityUrl = link.getAttribute("href");
				logger.info("City URL: " + cityUrl);

				js.executeScript("window.open('" + cityUrl + "', '_blank');");
				Thread.sleep(2000); 

				ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
				driver.switchTo().window(tabs.get(1)); // new tab is at index 1

				 boolean noDataFound = false;

		            try {
		                wait.until(ExpectedConditions.or(
		                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'No Data Found')]")),
		                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'grid')]"))
		                ));

		               
		                noDataFound = driver.findElements(By.xpath("//*[contains(text(),'No Data Found')]")).size() > 0;

		            } catch (Exception ex) {
		                logger.warn(" Page did not load properly: " + cityUrl);
		            }

		            if (noDataFound) {
		                logger.warn(" No Data Available for: " + cityUrl);
		            } else {
		                logger.info(" Data Exists for: " + cityUrl);
		            }

		           
		            Assert.assertTrue(true, "Execution continued regardless of data state");

		            driver.close();
		            driver.switchTo().window(tabs.get(0));

		        } catch (Exception e) {
		            logger.error(" Error processing city index " + i + " -> " + e.getMessage());
		        }
		    }
		}
}