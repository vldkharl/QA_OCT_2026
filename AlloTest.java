import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AlloTest {

    private static final By GOOGLE_ACCEPT_BUTTON = By.id("L2AGLb");
    private static final By ALLO_SEARCH_INPUT = By.id("search-form__input");
    private static final By PRODUCT_LINKS = By.cssSelector("a.product-card__title");

    private static final By CHARACTERISTICS_TAB = By.xpath(
            "//*[self::a or self::button or self::span]" +
                    "[contains(text(),'Характеристики')]");
    private static final By PROCESSOR = By.xpath(
            "//*[normalize-space(.)='Процессор' or normalize-space(.)='Процесор'" +
                    " or normalize-space(.)='Процессор:' or normalize-space(.)='Процесор:']");

    private static final int PRODUCTS_COUNT = 3;

    private static WebDriver driver;
    private static WebDriverWait wait;

    public static void main(String[] args) {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            openGoogleAndAcceptCookies();
            openAllo();
            searchPhone("xiaomi смартфон");;

            List<String> links = getFirstProductLinks(PRODUCTS_COUNT);
            for (int i = 0; i < links.size(); i++) {
                System.out.println("=== Телефон " + (i + 1) + " ===");
                printProductInfo(links.get(i));
            }
        } finally {
            driver.quit();
        }
    }

    private static void openGoogleAndAcceptCookies() {
        driver.get("https://www.google.com");
        try {
            WebElement accept = wait.until(
                    ExpectedConditions.elementToBeClickable(GOOGLE_ACCEPT_BUTTON));
            accept.click();
            System.out.println("Куки гугла приняты");
        } catch (TimeoutException e) {
            System.out.println("Окна с куки от гугла нету, работаем дальше");
        }
    }

    private static void openAllo() {
        driver.get("https://allo.ua/ru/");
    }

    private static void searchPhone(String phoneName) {
        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(ALLO_SEARCH_INPUT));
        searchInput.sendKeys(phoneName);
        searchInput.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("catalogsearch"));

        wait.until(ExpectedConditions.presenceOfElementLocated(PRODUCT_LINKS));
    }

    private static List<String> getFirstProductLinks(int count) {
        List<WebElement> cards = driver.findElements(PRODUCT_LINKS);
        List<String> links = new ArrayList<>();

        for (int i = 0; i < Math.min(count, cards.size()); i++) {
            links.add(cards.get(i).getAttribute("href"));
        }
        return links;
    }

    private static void printProductInfo(String link) {
        driver.get(link);

        try {
            List<WebElement> tabs = driver.findElements(CHARACTERISTICS_TAB);
            if (!tabs.isEmpty()) {
                tabs.get(0).click();
            }

            WebElement label = wait.until(
                    ExpectedConditions.presenceOfElementLocated(PROCESSOR));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", label);

            String labelText = clean(label.getAttribute("textContent"));

            WebElement row = label;
            String rowText = labelText;
            for (int i = 0; i < 3 && rowText.equals(labelText); i++) {
                row = row.findElement(By.xpath("./.."));
                rowText = clean(row.getAttribute("textContent"));
            }

            System.out.println("Процесор: " + rowText);
        } catch (WebDriverException e) {
            System.out.println("Процесор: не найден");
        }
    }

    private static String clean(String text) {
        return text == null ? "" : text.replaceAll("\\s+", " ").trim();
    }
}