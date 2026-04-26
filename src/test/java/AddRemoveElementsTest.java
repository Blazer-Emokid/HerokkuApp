import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class AddRemoveElementsTest {

    private WebDriver driver;
    private static final String BASE_URL = "http://the-internet.herokuapp.com/add_remove_elements/";

    // Локаторы
    private static final By ADD_ELEMENT_BUTTON = By.xpath("//button[text()='Add Element']");
    private static final By DELETE_BUTTON = By.xpath("//button[text()='Delete']");

    @Before
    public void setUp() {
        // Настройка ChromeDriver
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--inkognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    @Test
    public void testAddAndRemoveElements() {
        // 1. Добавляем 2 элемента
        addElements(2);

        // Проверяем, что появилось 2 кнопки Delete
        List<WebElement> deleteButtons = driver.findElements(DELETE_BUTTON);
        assertEquals("Должно быть 2 кнопки Delete", 2, deleteButtons.size());

        // 2. Удаляем 1 элемент (первый Delete)
        deleteButtons.get(0).click();

        // 3. Проверяем количество оставшихся элементов Delete
        List<WebElement> remainingButtons = driver.findElements(DELETE_BUTTON);
        assertEquals("Должна остаться 1 кнопка Delete", 1, remainingButtons.size());

    }

    /**
     * Вспомогательный метод для добавления N элементов
     */
    private void addElements(int count) {
        WebElement addButton = driver.findElement(ADD_ELEMENT_BUTTON);
        for (int i = 0; i < count; i++) {
            addButton.click();
            // Небольшая задержка для стабильности
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}