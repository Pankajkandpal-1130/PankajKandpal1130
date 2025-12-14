package DiscoverCollege;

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

public class ContentWriter extends Launch {

	@Test
	public void ContentwriterNamevisible() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {
		  
		    WebElement hoverIntoDiscover = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//div[contains(@class,'relative flex items-center gap-x-2 font-inter')]")
		    ));

		   
		    js.executeScript("arguments[0].scrollIntoView(true);", hoverIntoDiscover);
		    Thread.sleep(4000);
		    js.executeScript("arguments[0].dispatchEvent(new MouseEvent('mouseover', {bubbles: true}));", hoverIntoDiscover);
		    Thread.sleep(4000);
		    
		    WebElement clickOnColleges = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("(//a[@href='/colleges-in-india'])[1]")
		    ));

		    js.executeScript("arguments[0].click();", clickOnColleges); // JS click (safe for headless)

		    
		    WebElement validateName = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[contains(@class,'my-2 flex items-center gap-x-2')]")
		    ));

		    logger.info(" Validation text: " + validateName.getText());

		} catch (Exception e) {
		    logger.error("❌ Error during automation: " + e.getMessage(), e);
		}
	}

	@Test
	public void validateMorebutton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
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
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {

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

	@Test
	public void Validatecontent() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		WebElement clickoncolleges = driver.findElement(By.xpath("(//a[@href=\"/colleges-in-india\"])[1]"));
		clickoncolleges.click();
		Thread.sleep(2000);

		WebElement ValidateContentwriterDiv = driver
				.findElement(By.xpath("//div[@class=\"relative mb-2 flex w-full rounded bg-white px-4 border\"]"));
		if (ValidateContentwriterDiv.isDisplayed()) {
			logger.info("Content write Div is visible");
		} else {
			logger.info("Content writer Div is not visible");
		}
	}

	@Test
	public void validateAllTheDataInParagraph() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverIntoDiscover).build().perform();

	
		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();
		Thread.sleep(4000);

		List<WebElement> paragraphList = driver.findElements(By.xpath("//p[@style='text-align:justify;']"));

		for (int i = 0; i < paragraphList.size(); i++) {
			WebElement paragraph = paragraphList.get(i);
			Assert.assertEquals(paragraph.getTagName(), "p", "Element at index " + i + " is not a <p> tag!");
			logger.info("Paragraph " + (i + 1) + " is correctly inside a <p> tag: " + paragraph.getText());
		}

		logger.info("All paragraphs are correctly inside <p> tags.");

	}

	@Test
	public void ValidateReadMoreButton() throws InterruptedException {
		

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverIntoDiscover).build().perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();

		WebElement readMoreButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Read More']")));

		Assert.assertTrue(readMoreButton.isEnabled(), "'Read More' button is not clickable!");

		readMoreButton.click();
		Thread.sleep(4000);

		WebElement readLessButton = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Read Less']")));

		Assert.assertTrue(readLessButton.isDisplayed(), "'Read Less' button is not visible after clicking Read More!");
		logger.info("'Read More' button clicked successfully and content expanded.");
	}

	@Test
	public void ScrollDownUptoReadlessButton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement hoverIntoDiscover = driver.findElement(By.xpath(
				"//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverIntoDiscover).build().perform();

		WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
		clickOnColleges.click();

		
		WebElement readMoreButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Read More']")));

		Assert.assertTrue(readMoreButton.isEnabled(), "'Read More' button is not clickable!");

		readMoreButton.click();
		Thread.sleep(4000);

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		WebElement readLessButton = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Read Less']")));

		jse.executeScript("arguments[0].scrollIntoView(true);", readLessButton);
		Thread.sleep(1000);
		Assert.assertTrue(readLessButton.isDisplayed(), "'Read Less' button is not visible after scrolling!");
		logger.info("Scrolled to 'Read Less' button successfully.");
		
	}
	
	
	@Test
	public void clickOnReadLessButton() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

       
        WebElement hoverIntoDiscover = driver.findElement(By.xpath(
            "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
        Actions action = new Actions(driver);
        action.moveToElement(hoverIntoDiscover).build().perform();

        WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
        clickOnColleges.click();

       
        WebElement readMoreButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Read More']"))
        );
        Assert.assertTrue(readMoreButton.isEnabled(), "'Read More' button is not clickable!");

       
        readMoreButton.click();
        Thread.sleep(4000);

       
        WebElement readLessButton = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Read Less']"))
        );

        
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", readLessButton);

        
        try {
            wait.until(ExpectedConditions.elementToBeClickable(readLessButton));
            readLessButton.click();
        } catch (Exception e) {
           
            js.executeScript("arguments[0].click();", readLessButton);
        }
        Thread.sleep(4000);

        
        WebElement readMoreButtonAfter = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Read More']"))
        );
        Assert.assertTrue(readMoreButtonAfter.isDisplayed(), "'Read More' button did not reappear!");

        logger.info("'Read Less' button clicked successfully and content collapsed.");
    }
}
