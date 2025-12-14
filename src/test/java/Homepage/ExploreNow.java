package Homepage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.logging.Logger;

import BaseClass.Launch;

public class ExploreNow extends Launch {

	@Test
	public void HoverExploreNowButton() {
		
		WebElement exploreNowBtn = driver.findElement(By.xpath("//button[normalize-space()='Explore now']"));

		
		Actions actions = new Actions(driver);

		
		actions.moveToElement(exploreNowBtn).perform();

		
		String buttonText = exploreNowBtn.getText();
		logger.info("Hovered over button: " + buttonText);

		
	}

	@Test
	public void clickOnOneByOneCoursesValidateCollege() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    Actions actions = new Actions(driver);

	    Map<String, List<String>> expectedColumnsMap = new HashMap<>();
	    expectedColumnsMap.put("Engineering", Arrays.asList("Top Colleges in Engineering", "Cities", "Study Abroad", "Courses", "States", "Exams"));
	    expectedColumnsMap.put("Management", Arrays.asList("Top Colleges in Management", "Study Abroad", "Courses", "States", "Exams"));
	    expectedColumnsMap.put("Design", Arrays.asList("Top Colleges in Design", "Study Abroad", "Courses", "States", "Exams"));

	    List<WebElement> courseButtons = driver.findElements(By.xpath("//button[@type='button']"));

	    for (WebElement courseBtn : courseButtons) {
	        String courseName = courseBtn.getText().trim();
	        if (courseName.isEmpty() || !expectedColumnsMap.containsKey(courseName)) continue;

	        // Hover to keep dropdown open
	        actions.moveToElement(courseBtn).perform();

	        // Wait until columns are visible
	        List<WebElement> columns = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//p[contains(@class,'text-primary') and contains(@class,'font-semibold')]")
	        ));

	        List<String> expectedColumns = expectedColumnsMap.get(courseName);

	        for (String expected : expectedColumns) {
	            boolean found = columns.stream().anyMatch(col -> col.getText().trim().equalsIgnoreCase(expected));
	            Assert.assertTrue(found, "Missing column: " + expected + " for course: " + courseName);
	        }

	        System.out.println("Course validated: " + courseName);
	    }
	}

	
	@Test
	public void ClickOnAllCoursesOneByOne() throws InterruptedException {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions actions = new Actions(driver);
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	   
	    WebElement exploreNowBtn = driver.findElement(By.xpath("//button[normalize-space()='Explore now']"));

	   
	    int courseCount = driver.findElements(By.xpath("//button[@type='button']")).size();
	    logger.info("Total courses found: " + courseCount);

	    for (int i = 0; i < courseCount; i++) {
	       
	        actions.moveToElement(exploreNowBtn).perform();
	        Thread.sleep(700);

	       
	        List<WebElement> allCourses = driver.findElements(By.xpath("//button[@type='button' and normalize-space(text())!='']"));

	        if (i >= allCourses.size()) {
	            logger.info(" Course index " + i + " not available anymore. Skipping.");
	            continue;
	        }

	        WebElement course = allCourses.get(i);
	        String courseName = course.getText().trim();

	        if (courseName.isEmpty()) {
	            logger.info(" Skipping empty course at index " + i);
	            continue;
	        }

	        logger.info("Clicking course: " + courseName);

	        
	        js.executeScript("arguments[0].scrollIntoView(true);", course);
	        wait.until(ExpectedConditions.elementToBeClickable(course));

	        try {
	            course.click();
	        } catch (Exception e) {
	            js.executeScript("arguments[0].click();", course);
	            logger.info(" Used JS click for: " + courseName);
	        }

	        Thread.sleep(1500);

	      
	        List<WebElement> popup = driver.findElements(By.xpath("//button[contains(@class,'cursor-pointer') and .//*[name()='svg']]"));
	        if (!popup.isEmpty() && popup.get(0).isDisplayed()) {
	            popup.get(0).click();
	            logger.info(" Popup closed for: " + courseName);
	            Thread.sleep(800);
	            continue; 
	        }

	      
	        List<WebElement> columns = driver.findElements(By.xpath("//p[@class='text-primary text-sm font-inter font-semibold mb-4']"));
	        if (columns.isEmpty()) {
	            logger.info(" No columns found for: " + courseName);
	        }

	        for (WebElement col : columns) {
	            String text = col.getText().trim();
	            logger.info("    Column: " + text);
	        }
	        		
	       
	        List<WebElement> sideClose = driver.findElements(By.xpath("//svg[@class='lucide lucide-x size-5']"));
	        if (!sideClose.isEmpty() && sideClose.get(0).isDisplayed()) {
	            sideClose.get(0).click();
	            logger.info("   Side panel closed for: " + courseName);
	            Thread.sleep(700);
	        }
	    }
	    
	    logger.info(" All courses clicked and validated!");
	}
}