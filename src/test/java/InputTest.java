import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class InputTest {

    private WebDriver driver;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/inputs";
    private static final By INPUT_FIELD = By.tagName("input");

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
    public void testInputVariousValues() {
        WebElement inputField = driver.findElement(INPUT_FIELD);

        // Очищаем поле перед каждым действием
        inputField.clear();

        // 1. Проверка ввода цифровых значений
        inputField.sendKeys("12345");
        assertEquals("Ввод цифр должен работать", "12345", inputField.getAttribute("value"));

        // Очищаем поле
        inputField.clear();

        // 2. Проверка ввода отрицательных чисел
        inputField.sendKeys("-999");
        assertEquals("Ввод отрицательных чисел должен работать", "-999", inputField.getAttribute("value"));

        // Очищаем поле
        inputField.clear();

        // 3. Проверка ввода десятичных чисел
        inputField.sendKeys("3.14159");
        assertEquals("Ввод десятичных чисел должен работать", "3.14159", inputField.getAttribute("value"));

        // Очищаем поле
        inputField.clear();

        // 4. Проверка ввода нечисловых значений (буквы)
        inputField.sendKeys("abc");
        assertEquals("Буквы не должны отображаться", "", inputField.getAttribute("value"));

        // Очищаем поле
        inputField.clear();

        // 5. Проверка ввода нечисловых значений (спецсимволы)
        inputField.sendKeys("!@#$%^&*()");
        assertEquals("Спецсимволы не должны отображаться", "", inputField.getAttribute("value"));

        // Очищаем поле
        inputField.clear();

        // 6. Проверка смешанного ввода (цифры + буквы)
        inputField.sendKeys("123abc456");
        assertEquals("Должны отобразиться только цифры", "123456", inputField.getAttribute("value"));
    }

    @Test
    public void testArrowUpAndArrowDown() {
        WebElement inputField = driver.findElement(INPUT_FIELD);

        // Очищаем поле
        inputField.clear();

        // 1. Тестируем стрелку вверх (увеличение значения)
        inputField.sendKeys("0");
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("Стрелка вверх должна увеличить значение до 1", "1", inputField.getAttribute("value"));

        // Еще раз нажимаем стрелку вверх
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("Стрелка вверх должна увеличить значение до 2", "2", inputField.getAttribute("value"));

        // Многократное нажатие стрелки вверх
        for (int i = 0; i < 5; i++) {
            inputField.sendKeys(Keys.ARROW_UP);
        }
        assertEquals("После 5 нажатий значение должно стать 7", "7", inputField.getAttribute("value"));

        // 2. Тестируем стрелку вниз (уменьшение значения)
        for (int i = 0; i < 3; i++) {
            inputField.sendKeys(Keys.ARROW_DOWN);
        }
        assertEquals("После 3 нажатий стрелки вниз значение должно стать 4", "4", inputField.getAttribute("value"));
    }

    @Test
    public void testArrowKeysWithDifferentStartValues() {
        WebElement inputField = driver.findElement(INPUT_FIELD);

        // Тест с отрицательным числом
        inputField.clear();
        inputField.sendKeys("-5");
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("Стрелка вверх должна увеличить -5 до -4", "-4", inputField.getAttribute("value"));

        inputField.sendKeys(Keys.ARROW_DOWN);
        assertEquals("Стрелка вниз должна уменьшить -4 до -5", "-5", inputField.getAttribute("value"));

        // Тест с десятичным числом
        inputField.clear();
        inputField.sendKeys("10.5");
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("Стрелка вверх должна увеличить 10.5 до 11", "11", inputField.getAttribute("value"));

        inputField.clear();
        inputField.sendKeys("10.5");
        inputField.sendKeys(Keys.ARROW_DOWN);
        assertEquals("Стрелка вниз должна уменьшить 10.5 до 10", "10", inputField.getAttribute("value"));
    }

    @Test
    public void testCombinedInputAndArrows() {
        WebElement inputField = driver.findElement(INPUT_FIELD);

        // Комбинированный тест: ввод значения и использование стрелок
        inputField.clear();
        inputField.sendKeys("100");
        assertEquals("100", inputField.getAttribute("value"));

        // Увеличиваем стрелкой вверх
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("101", inputField.getAttribute("value"));

        // Уменьшаем стрелкой вниз дважды
        inputField.sendKeys(Keys.ARROW_DOWN);
        inputField.sendKeys(Keys.ARROW_DOWN);
        assertEquals("99", inputField.getAttribute("value"));

        // Добавляем цифры после стрелок
        inputField.sendKeys("5");
        assertEquals("995", inputField.getAttribute("value"));
    }

    @Test
    public void testEmptyInput() {
        WebElement inputField = driver.findElement(INPUT_FIELD);

        // Пустое поле + стрелка вверх
        inputField.clear();
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("При пустом поле стрелка вверх должна установить 1",
                "1", inputField.getAttribute("value"));

        // Пустое поле + стрелка вниз
        inputField.clear();
        inputField.sendKeys(Keys.ARROW_DOWN);
        assertEquals("При пустом поле стрелка вниз должна установить -1",
                "-1", inputField.getAttribute("value"));

    }

    @Test
    public void testNonNumericWithArrows() {
        WebElement inputField = driver.findElement(INPUT_FIELD);

        // Ввод букв + стрелки
        inputField.clear();
        inputField.sendKeys("abc");
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("В поле с буквами стрелка вверх меняет значение на 1",
                "1", inputField.getAttribute("value"));

        inputField.sendKeys(Keys.ARROW_DOWN);
        assertEquals("В поле с буквами стрелка вниз меняет значение на 0",
                "0", inputField.getAttribute("value"));

        // Ввод спецсимволов + стрелки
        inputField.clear();
        inputField.sendKeys("!@#$%^&*()");
        inputField.sendKeys(Keys.ARROW_UP);
        assertEquals("В поле со спецсимволами стрелка вверх меняет значение на 1",
                "1", inputField.getAttribute("value"));
        inputField.sendKeys(Keys.ARROW_DOWN);
        assertEquals("В поле со спецсимволами стрелка вниз меняет значение на 0",
                "0", inputField.getAttribute("value"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}