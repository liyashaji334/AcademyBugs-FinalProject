package Utilitys;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	private static final int DEFAULT_TIMEOUT = 15;

    public static WebElement waitForVisible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }
    public static void waitForInvisibility(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    public static WebElement waitForStaleElement(WebDriver driver, WebElement oldElement, By locator, int timeoutInSeconds) 
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.stalenessOf(oldElement)); // Wait until old element becomes stale
        return driver.findElement(locator); // Return the new re-located element
    }
    public static boolean waitForUrlContains(WebDriver driver, String partialUrl) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.urlContains(partialUrl));
    }
    public static void clickSafely(WebDriver driver, By locator) {
        int attempts = 0;
        int maxAttempts = 5;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        while (attempts < maxAttempts) {
            try {
                WebElement el = wait.until(ExpectedConditions.refreshed(
                        ExpectedConditions.elementToBeClickable(locator)));
                el.click();
                return; // success
            } catch (StaleElementReferenceException e) {
                System.out.println("StaleElementReferenceException on attempt " + (attempts + 1));
                attempts++;
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            } catch (ElementClickInterceptedException e) {
                System.out.println("Click intercepted on attempt " + (attempts + 1));
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].click();", driver.findElement(locator));
                return;
            }
        }
        throw new RuntimeException("Failed to click element after " + maxAttempts + " attempts: " + locator);
    }
    public static void clickOutsidePopup(WebDriver driver) {
        try {
            Actions actions = new Actions(driver);
            actions.moveByOffset(10, 10).click().perform();
            System.out.println("Clicked outside popup to close it");
        } catch (Exception e) {
            System.out.println("Failed to click outside popup: " + e.getMessage());
        }
    }
}
