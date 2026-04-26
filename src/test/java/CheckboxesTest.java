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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CheckboxesTest {

    private WebDriver driver;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/checkboxes";
    private static final By CHECKBOXES = By.cssSelector("[type=checkbox]");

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
    public void testCheckboxesManipulation() {
        // Находим все флажки на странице (их должно быть 2)
        List<WebElement> checkboxes = driver.findElements(CHECKBOXES);

        // 1. Проверяем, что первый флажок не отмечен
        WebElement firstCheckbox = checkboxes.get(0);
        assertFalse("Первый флажок должен быть не отмечен изначально", firstCheckbox.isSelected());

        // 2. Отмечаем первый флажок
        firstCheckbox.click();

        // 3. Проверяем, что первый флажок стал отмечен
        assertTrue("Первый флажок должен быть отмечен после клика", firstCheckbox.isSelected());

        // 4. Проверяем, что второй флажок изначально отмечен
        WebElement secondCheckbox = checkboxes.get(1);
        assertTrue("Второй флажок должен быть отмечен изначально", secondCheckbox.isSelected());

        // 5. Снимаем отметку со второго флажка
        secondCheckbox.click();

        // 6. Проверяем, что второй чекбокс стал не отмечен
        assertFalse("Второй чекбокс должен быть не отмечен после клика", secondCheckbox.isSelected());
    }

    // Дополнительный тест для проверки работы с флажкками по индексу
    @Test
    public void testToggleBothCheckboxes() {
        List<WebElement> checkboxes = driver.findElements(CHECKBOXES);
        WebElement firstCheckbox = checkboxes.get(0);
        WebElement secondCheckbox = checkboxes.get(1);

        // Запоминаем начальные состояния
        boolean firstInitialState = firstCheckbox.isSelected();
        boolean secondInitialState = secondCheckbox.isSelected();

        // Переключаем оба флажка
        firstCheckbox.click();
        secondCheckbox.click();

        // Проверяем инверсию состояния
        assertTrue("Первый флажок должен изменить состояние",
                firstCheckbox.isSelected() != firstInitialState);
        assertTrue("Второй флажок должен изменить состояние",
                secondCheckbox.isSelected() != secondInitialState);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}