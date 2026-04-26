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

public class TableTest {

    private WebDriver driver;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/tables";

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
    public void testTable1AllCells() {
        System.out.println("=== Полная проверка таблицы Example 1 ===");

        String[][] expectedContent = {
                {"Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"},
                {"Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"},
                {"Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"},
                {"Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com"}
        };

        List<String> errors = new ArrayList<>();

        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 5; col++) {
                String xpath = String.format("//table//tr[%d]//td[%d]", row, col);
                WebElement cell = driver.findElement(By.xpath(xpath));
                String actualValue = cell.getText();
                String expectedValue = expectedContent[row - 1][col - 1];

                System.out.printf("Строка %d, Колонка %d: '%s' == '%s'%n",
                        row, col, actualValue, expectedValue);

                if (!actualValue.equals(expectedValue)) {
                    errors.add(String.format("Строка %d, Колонка %d: ожидалось '%s', получено '%s'",
                            row, col, expectedValue, actualValue));
                }
            }
        }

        if (!errors.isEmpty()) {
            StringBuilder errorMessage = new StringBuilder();
            errorMessage.append("Найдены ошибки в таблице Example 1:\n");
            for (String error : errors) {
                errorMessage.append("  - ").append(error).append("\n");
            }
            throw new AssertionError(errorMessage.toString());
        }

        System.out.println("Все 20 ячеек таблицы Example 1 проверены успешно.");
    }

    @Test
    public void testTable2AllCells() {
        System.out.println("=== Полная проверка таблицы Example 2 ===");

        String[][] expectedContent = {
                {"Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"},
                {"Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"},
                {"Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"},
                {"Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com"}
        };

        List<String> errors = new ArrayList<>();

        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 5; col++) {
                String xpath = String.format("//table[@id='table2']//tr[%d]//td[%d]", row, col);
                WebElement cell = driver.findElement(By.xpath(xpath));
                String actualValue = cell.getText();
                String expectedValue = expectedContent[row - 1][col - 1];

                System.out.printf("Строка %d, Колонка %d: '%s' == '%s'%n",
                        row, col, actualValue, expectedValue);

                if (!actualValue.equals(expectedValue)) {
                    errors.add(String.format("Строка %d, Колонка %d: ожидалось '%s', получено '%s'",
                            row, col, expectedValue, actualValue));
                }
            }
        }

        if (!errors.isEmpty()) {
            StringBuilder errorMessage = new StringBuilder();
            errorMessage.append("Найдены ошибки в таблице Example 2:\n");
            for (String error : errors) {
                errorMessage.append("  - ").append(error).append("\n");
            }
            throw new AssertionError(errorMessage.toString());
        }

        System.out.println("Все 20 ячеек таблицы Example 2 проверены успешно.");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}