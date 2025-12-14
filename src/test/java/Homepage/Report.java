package Homepage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import BaseClass.Launch;

public class Report extends Launch {
	
	@Test
	public void HoverintoDiscover() {
		WebElement hoverintodiscover = driver.findElement(By.xpath(
				"//div[@class=\"relaive flex items-center gap-x-2 font-inter text-sm font-light lg:ml-6 cursor-pointer h-full text-white\"]"));
		Actions action = new Actions(driver);
		action.moveToElement(hoverintodiscover).build().perform();

		if (hoverintodiscover.isEnabled()) {
			logger.info("Discover button is Displayed");
		} else {
			logger.info("Discover page is not visible");
		}

	}

}
