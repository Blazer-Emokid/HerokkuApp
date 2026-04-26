import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class TyposTest {

    private WebDriver driver;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/typos";
    private static final By PARAGRAPH = By.tagName("p");

    @Before
    public void setUp() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--inkognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(BASE_URL);
    }

    @Test
    public void testTyposWithMultipleRefresh() {
        int maxAttempts = 10;
        List<Integer> failedAttempts = new ArrayList<>();
        List<String> errorMessages = new ArrayList<>();

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            List<WebElement> paragraphs = driver.findElements(PARAGRAPH);
            boolean hasCorrectText = false;
            boolean hasTypo = false;
            String typoText = "";

            for (WebElement p : paragraphs) {
                String text = p.getText();
                if (text.contains("won,t")) {
                    hasTypo = true;
                    typoText = text;
                    break;
                } else if (text.contains("won't") || text.contains("won’t")) {
                    hasCorrectText = true;
                    break;
                }
            }

            if (hasTypo) {
                failedAttempts.add(attempt);
                errorMessages.add("Попытка №" + attempt + ": обнаружена опечатка 'won,t' в тексте: '" + typoText + "'");
                System.out.println("Попытка №" + attempt + ": ОШИБКА - найдена опечатка");
            } else if (hasCorrectText) {
                System.out.println("Попытка №" + attempt + ": УСПЕХ - текст корректен");
            } else {
                System.out.println("Попытка №" + attempt + ": проверяемый текст не найден");
            }

            if (attempt < maxAttempts) {
                driver.navigate().refresh();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (!failedAttempts.isEmpty()) {
            StringBuilder errorReport = new StringBuilder();
            errorReport.append("\n========================================\n");
            errorReport.append("ТЕСТ ПРОВАЛЕН: обнаружены опечатки при обновлениях\n");
            errorReport.append("========================================\n");
            errorReport.append("Всего попыток: ").append(maxAttempts).append("\n");
            errorReport.append("Количество неудачных попыток: ").append(failedAttempts.size()).append("\n");
            errorReport.append("Номера неудачных попыток: ").append(failedAttempts).append("\n\n");
            errorReport.append("Детали ошибок:\n");
            for (String error : errorMessages) {
                errorReport.append("  - ").append(error).append("\n");
            }
            errorReport.append("========================================");

            fail(errorReport.toString());
        }

        System.out.println("\n========================================");
        System.out.println("ТЕСТ ПРОЙДЕН: все " + maxAttempts + " попыток успешны");
        System.out.println("========================================");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}