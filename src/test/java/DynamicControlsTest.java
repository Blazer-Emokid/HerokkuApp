import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.*;

public class DynamicControlsTest {

    @Test
    public void checkDynamicControls() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notification");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        WebElement removeButton = driver.findElement(By.xpath("//button[text()='Remove']"));
        removeButton.click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("message"), "It's gone!"));

        boolean checkboxExists = !driver.findElements(By.cssSelector("#checkbox-example input[type='checkbox']")).isEmpty();
        assertFalse(checkboxExists);

        WebElement input = driver.findElement(By.cssSelector("#input-example input"));
        assertFalse(input.isEnabled());

        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("message"), "It's enabled!"));

        assertTrue(input.isEnabled());

        driver.quit();
    }
}