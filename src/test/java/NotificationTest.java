import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.*;

public class NotificationTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/notification_message_rendered";

    private static final By CLICK_HERE_LINK = By.linkText("Click here");
    private static final By NOTIFICATION = By.cssSelector("#flash, .flash");

    @Before
    public void setUp() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--inkognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get(BASE_URL);
    }

    @Test
    public void testNotificationMessage() {
        WebElement clickHereLink = driver.findElement(CLICK_HERE_LINK);
        clickHereLink.click();

        WebElement notification = wait.until(ExpectedConditions.visibilityOfElementLocated(NOTIFICATION));
        String notificationText = notification.getText();

        assertNotNull("Уведомление не появилось", notification);
        assertTrue("Текст уведомления не должен быть пустым",
                notificationText != null && !notificationText.isEmpty());

        boolean isValid = notificationText.contains("Action successful") ||
                notificationText.contains("Action unsuccesful");

        assertTrue("Текст уведомления должен содержать 'Action successful' или 'Action unsuccessful', но получено: " +
                notificationText, isValid);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}