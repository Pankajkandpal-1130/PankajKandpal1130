package DiscoverCollege;

import java.time.Duration;
import java.util.ArrayList;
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

public class Banner extends Launch{
	
	@Test
	public void ValidateBanner() throws InterruptedException {  
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    JavascriptExecutor js = (JavascriptExecutor) driver;

    
    WebElement hoverIntoDiscover = driver.findElement(By.xpath(
        "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
    Actions action = new Actions(driver);
    action.moveToElement(hoverIntoDiscover).build().perform();

   
    WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
    clickOnColleges.click();
    Thread.sleep(4000);
    
  WebElement validateBannervisible = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class=\"hide-scrollbar mx-auto flex grid-cols-3 flex-nowrap items-center gap-x-4 overflow-x-auto p-4 lg:grid lg:w-[85%] lg:max-w-screen-xl 2xl:w-11/12\"])[1]")));
		
  Assert.assertTrue(validateBannervisible.isDisplayed(), " Banner is not visible!");
  logger.info(" Banner is visible on Colleges page.");
		
	}
	
	@Test
	public void CalculateTotalNoOfBanner() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    
	    WebElement hoverIntoDiscover = driver.findElement(By.xpath(
	        "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
	    Actions action = new Actions(driver);
	    action.moveToElement(hoverIntoDiscover).build().perform();

	  
	    WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
	    clickOnColleges.click();
	    Thread.sleep(4000);

	  
	    List<WebElement> banners = driver.findElements(By.xpath(
	        "//div[@class='flex h-24 w-full min-w-[21.5rem] items-center justify-center overflow-hidden rounded bg-gray-50 shadow-md md:min-w-fit']"
	    ));

	    int totalBanners = banners.size();
	    logger.info(" Total number of banners found: " + totalBanners);

	    for (int i = 0; i < totalBanners; i++) {
	        WebElement banner = banners.get(i);

	      
	        String bannerUrl = "";
	        try {
	            bannerUrl = banner.findElement(By.tagName("a")).getAttribute("href");
	        } catch (Exception e1) {
	            try {
	                bannerUrl = banner.findElement(By.tagName("img")).getAttribute("src");
	            } catch (Exception e2) {
	                bannerUrl = "No URL found for this banner";
	            }
	        }

	        logger.info("Banner " + (i + 1) + " URL: " + bannerUrl);
	    }
	    
	    
	}
	
	@Test
	public void validateAllBannerLinks() throws InterruptedException {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    Actions action = new Actions(driver);

	   
	    WebElement hoverIntoDiscover = driver.findElement(By.xpath(
	        "//div[@class='relative flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white']"));
	    action.moveToElement(hoverIntoDiscover).perform();

	    
	    WebElement clickOnColleges = driver.findElement(By.xpath("(//a[@href='/colleges-in-india'])[1]"));
	    clickOnColleges.click();
	    Thread.sleep(4000);

	   
	    List<WebElement> banners = driver.findElements(By.xpath(
	        "//div[@class='flex h-24 w-full min-w-[21.5rem] items-center justify-center overflow-hidden rounded bg-gray-50 shadow-md md:min-w-fit']//a"
	    ));

	    int totalBanners = banners.size();
	    logger.info(" Total banners found: " + totalBanners);

	  
	    for (int i = 0; i < totalBanners; i++) {
	       
	        banners = driver.findElements(By.xpath(
	            "//div[@class='flex h-24 w-full min-w-[21.5rem] items-center justify-center overflow-hidden rounded bg-gray-50 shadow-md md:min-w-fit']//a"
	        ));

	        WebElement banner = banners.get(i);
	        String bannerUrl = banner.getAttribute("href");
	        logger.info(" Clicking Banner " + (i + 1) + ": " + bannerUrl);

	        
	        js.executeScript("window.open(arguments[0], '_blank');", bannerUrl);
	        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
	        driver.switchTo().window(tabs.get(1));

	        
	        try {
	            boolean notFound = driver.getPageSource().toLowerCase().contains("data not found");
	            Assert.assertFalse(notFound, "❌ Banner " + (i + 1) + " opened with 'Data Not Found'");
	            logger.info(" Banner " + (i + 1) + " opened successfully without 'Data Not Found'.");
	        } catch (Exception e) {
	            Assert.fail(" Banner " + (i + 1) + " validation failed due to exception: " + e.getMessage());
	        }

	      
	        driver.close();
	        driver.switchTo().window(tabs.get(0));
	        Thread.sleep(2000);
	    }
	}
}
		
	

