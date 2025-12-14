package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;



import BaseClass.Launch;

public class HandlingPopup extends Launch {

	@Test
	public void handlepopup() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		
		Actions action=new Actions(driver);
		
		
		// Wait until the button is clickable
		WebElement counsellingBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@name=\"need_counselling\"]")));
		
	
		counsellingBtn.click();
		
		  try {
		        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
		        WebElement counsellingPopup = shortWait.until(ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//div[@class='flex w-full h-full']") // your popup's XPath
		        ));
		        	if(counsellingPopup.isDisplayed()) {
		        WebElement popupCloseButton = counsellingPopup.findElement(By.xpath(
		                ".//button[@class='absolute right-3 top-4 lg:right-5 lg:top-5 cursor-pointer text-lg font-bold']"
		        ));
		        popupCloseButton.click();
		        Thread.sleep(500);
		        	}
		    } catch (Exception e) {
		    	System.out.println(e.getMessage());
		        // Popup didn't appear, continue
		    }

		
	}
}
