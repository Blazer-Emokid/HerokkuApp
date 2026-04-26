import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class HoversTest {

    private WebDriver driver;
    private Actions actions;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://the-internet.herokuapp.com/hovers";
    private static final By PROFILE_FIGURES = By.className("figure");
    private static final By PROFILE_NAME = By.cssSelector(".figcaption h5");
    private static final By VIEW_PROFILE_LINK = By.cssSelector(".figcaption a");

    @Before
    public void setUp() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--inkognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        actions = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get(BASE_URL);
    }

    @Test
    public void testAllProfilesHoverAndClick() {
        List<WebElement> profiles = driver.findElements(PROFILE_FIGURES);

        assertEquals("Должно быть 3 профиля на странице", 3, profiles.size());

        List<String> errors = new ArrayList<>();

        for (int i = 0; i < profiles.size(); i++) {
            System.out.println("\n=== Проверка профиля " + (i + 1) + " ===");

            profiles = driver.findElements(PROFILE_FIGURES);
            WebElement profile = profiles.get(i);

            try {
                actions.moveToElement(profile).perform();
                System.out.println("Наведение на профиль " + (i + 1) + " выполнено");

                Thread.sleep(500);

                WebElement nameElement = profile.findElement(PROFILE_NAME);
                String actualName = nameElement.getText();
                String expectedName = "name: user" + (i + 1);

                System.out.println("Ожидаемое имя: " + expectedName);
                System.out.println("Фактическое имя: " + actualName);
                assertEquals("Имя профиля " + (i + 1) + " не соответствует",
                        expectedName, actualName);

                WebElement viewProfileLink = profile.findElement(VIEW_PROFILE_LINK);
                String linkUrl = viewProfileLink.getAttribute("href");
                System.out.println("Ссылка профиля: " + linkUrl);

                viewProfileLink.click();
                System.out.println("Клик по ссылке выполнен");

                String pageSource = driver.getPageSource();
                String currentUrl = driver.getCurrentUrl();

                assertFalse("Страница вернула 404 ошибку для профиля " + (i + 1),
                        pageSource.contains("404") ||
                                pageSource.contains("Not Found") ||
                                currentUrl.contains("404"));

                System.out.println("Профиль " + (i + 1) + " успешно проверен");

                driver.navigate().back();
                Thread.sleep(500);

            } catch (Exception e) {
                errors.add("Ошибка при проверке профиля " + (i + 1) + ": " + e.getMessage());
                e.printStackTrace();
                driver.navigate().to(BASE_URL);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        if (!errors.isEmpty()) {
            fail("Обнаружены ошибки:\n" + String.join("\n", errors));
        }

        System.out.println("\n=== Все профили успешно проверены ===");
    }

    @Test
    public void testProfileNamesAfterHover() {
        System.out.println("=== Проверка имен всех профилей ===");

        List<WebElement> profiles = driver.findElements(PROFILE_FIGURES);

        for (int i = 0; i < profiles.size(); i++) {
            profiles = driver.findElements(PROFILE_FIGURES);
            WebElement profile = profiles.get(i);

            actions.moveToElement(profile).perform();

            wait.until(ExpectedConditions.visibilityOf(
                    profile.findElement(PROFILE_NAME)
            ));

            WebElement nameElement = profile.findElement(PROFILE_NAME);
            String actualName = nameElement.getText();
            String expectedName = "name: user" + (i + 1);

            System.out.println("Профиль " + (i + 1) + ": " + actualName);
            assertEquals("Неверное имя для профиля " + (i + 1), expectedName, actualName);
        }

        System.out.println("Все имена профилей проверены успешно");
    }

    @Test
    public void testProfileLinksNotBroken() {
        System.out.println("=== Проверка ссылок всех профилей ===");

        List<WebElement> profiles = driver.findElements(PROFILE_FIGURES);

        for (int i = 0; i < profiles.size(); i++) {
            System.out.println("Проверка профиля " + (i + 1));

            profiles = driver.findElements(PROFILE_FIGURES);
            WebElement profile = profiles.get(i);

            actions.moveToElement(profile).perform();

            wait.until(ExpectedConditions.visibilityOf(
                    profile.findElement(VIEW_PROFILE_LINK)
            ));

            WebElement link = profile.findElement(VIEW_PROFILE_LINK);
            String href = link.getAttribute("href");

            assertNotNull("Ссылка профиля " + (i + 1) + " не найдена", href);
            assertFalse("Ссылка профиля " + (i + 1) + " пустая", href.isEmpty());
            assertTrue("Ссылка профиля " + (i + 1) + " должна содержать /users/" + (i + 1),
                    href.contains("/users/" + (i + 1)));

            System.out.println("  Ссылка: " + href);
        }

        System.out.println("Все ссылки профилей проверены");
    }

    @Test
    public void testEachProfilePageLoads() {
        System.out.println("=== Проверка загрузки страниц каждого профиля ===");

        List<WebElement> profiles = driver.findElements(PROFILE_FIGURES);

        for (int i = 0; i < profiles.size(); i++) {
            System.out.println("\nПереход на страницу профиля " + (i + 1));

            profiles = driver.findElements(PROFILE_FIGURES);
            WebElement profile = profiles.get(i);

            actions.moveToElement(profile).perform();

            wait.until(ExpectedConditions.visibilityOf(
                    profile.findElement(VIEW_PROFILE_LINK)
            ));

            WebElement link = profile.findElement(VIEW_PROFILE_LINK);
            String expectedUrl = BASE_URL + "/users/" + (i + 1);

            link.click();

            String currentUrl = driver.getCurrentUrl();
            String pageTitle = driver.getTitle();
            String pageSource = driver.getPageSource();

            System.out.println("  Текущий URL: " + currentUrl);
            System.out.println("  Заголовок: " + pageTitle);

            assertFalse("Страница профиля " + (i + 1) + " вернула 404 ошибку",
                    pageSource.contains("404") ||
                            pageSource.contains("Not Found") ||
                            currentUrl.contains("404"));

            driver.navigate().back();
            wait.until(ExpectedConditions.urlToBe(BASE_URL));
        }

        System.out.println("\nВсе страницы профилей загружены успешно");
    }

    @Test
    public void testHoverEffectWithExplicitWait() {
        System.out.println("=== Проверка появления элементов при наведении ===");

        List<WebElement> profiles = driver.findElements(PROFILE_FIGURES);

        for (int i = 0; i < profiles.size(); i++) {
            System.out.println("Проверка профиля " + (i + 1));

            profiles = driver.findElements(PROFILE_FIGURES);
            WebElement profile = profiles.get(i);

            actions.moveToElement(profile).perform();

            WebElement figcaption = profile.findElement(By.className("figcaption"));
            wait.until(ExpectedConditions.visibilityOf(figcaption));

            assertTrue("Элемент figcaption должен отображаться после наведения",
                    figcaption.isDisplayed());

            WebElement nameElement = profile.findElement(PROFILE_NAME);
            assertTrue("Имя должно отображаться после наведения",
                    nameElement.isDisplayed());

            WebElement linkElement = profile.findElement(VIEW_PROFILE_LINK);
            assertTrue("Ссылка должна отображаться после наведения",
                    linkElement.isDisplayed());

            System.out.println("  Все элементы успешно отображаются");
        }

        System.out.println("Эффект наведения работает корректно для всех профилей");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}