import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public class DropdownTest {

    private WebDriver driver;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/dropdown";
    private static final By DROPDOWN = By.id("dropdown");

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
    public void testDropdownManipulation() {
        // Находим элемент выпадающего списка
        WebElement dropdownElement = driver.findElement(DROPDOWN);

        // Создаем объект Select для работы с выпадающим списком
        Select dropdown = new Select(dropdownElement);

        // 1. Взять все элементы выпадающего списка и проверить их наличие
        List<WebElement> allOptions = dropdown.getOptions();

        // Проверяем, что в списке 3 элемента (включая "Please select an option")
        assertEquals("Должно быть 3 элемента в выпадающем списке", 3, allOptions.size());

        // Проверяем текст каждого элемента
        List<String> optionsText = allOptions.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        assertTrue("Должен быть элемент 'Please select an option'",
                optionsText.contains("Please select an option"));
        assertTrue("Должен быть элемент 'Option 1'",
                optionsText.contains("Option 1"));
        assertTrue("Должен быть элемент 'Option 2'",
                optionsText.contains("Option 2"));

        // 2. Выбрать первый пункт выпадашки (Option 1)
        dropdown.selectByVisibleText("Option 1");

        // 3. Проверить, что он выбран
        WebElement selectedOption = dropdown.getFirstSelectedOption();
        assertEquals("Должен быть выбран Option 1", "Option 1", selectedOption.getText());
        assertTrue("Option 1 должен быть выбран",
                dropdown.getFirstSelectedOption().getText().equals("Option 1"));

        // 4. Выбрать второй пункт выпадашки (Option 2)
        dropdown.selectByVisibleText("Option 2");

        // 5. Проверить, что он выбран
        selectedOption = dropdown.getFirstSelectedOption();
        assertEquals("Должен быть выбран Option 2", "Option 2", selectedOption.getText());
        assertTrue("Option 2 должен быть выбран",
                dropdown.getFirstSelectedOption().getText().equals("Option 2"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}