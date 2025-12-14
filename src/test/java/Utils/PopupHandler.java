package Utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class PopupHandler {

    public static void closePopup(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        // Multiple possible close button patterns
        List<By> closePatterns = List.of(
                By.xpath("//button[contains(text(),'Close')]"),
                By.xpath("//button[contains(text(),'×') or contains(text(),'X')]"),
                By.xpath("//button[contains(@class,'close')]"),
                By.xpath("//span[contains(text(),'×')]"),
                By.xpath("//div[contains(@class,'modal')]//button"),
                By.xpath("//button[contains(text(),'Cancel')]"),
                By.xpath("//button[contains(text(),'No thanks')]"),
                By.xpath("(//button)[last()]") // last fallback
        );

        for (By locator : closePatterns) {
            try {
                WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(locator));
                closeBtn.click();
                System.out.println(" Popup closed using locator: " + locator);
                Thread.sleep(500);
                return;
            } catch (Exception ignored) {}
        }

        System.out.println(" No popup detected.");
    }
}
