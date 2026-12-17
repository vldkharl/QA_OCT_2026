package org.prog.session12;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class GooglePage {

    private final static int ACCEPT_COOKIES_BTN_INDEX = 3;
    private final static int REJECT_COOKIES_BTN_INDEX = 2;

    private final static By COOKIE_BUTTONS =
            By.xpath("//a[contains(@href, 'cookies')]/../../../..//button");
    private final static By GOOGLE_SEARCH_FIELD = By.name("q");

    private WebDriver driver;

    public GooglePage(WebDriver driver) {
        this.driver = driver;
    }

    public void loadPage() {
        driver.get("https://google.com/");
    }

    public boolean isCookiesFormPresent() {
        return !driver.findElements(By.xpath(
                "//a[contains(@href, 'cookies')]")).isEmpty();
    }

    public void acceptCookiesForm() {
        List<WebElement> cookieButtons =
                driver.findElements(COOKIE_BUTTONS);
        cookieButtons.get(ACCEPT_COOKIES_BTN_INDEX).click();
    }

    public void declineCookiesForm() {
        List<WebElement> cookieButtons =
                driver.findElements(COOKIE_BUTTONS);
        cookieButtons.get(REJECT_COOKIES_BTN_INDEX).click();
    }

    public void setSearchValue(String value) {
        WebElement search = driver.findElement(GOOGLE_SEARCH_FIELD);
        search.sendKeys(value);
    }

    public String getSearchValue() {
        WebElement search = driver.findElement(GOOGLE_SEARCH_FIELD);
        return search.getAttribute("value");
    }

    public void performSearch() {
        WebElement search = driver.findElement(GOOGLE_SEARCH_FIELD);
        search.sendKeys(Keys.ENTER);
    }
}
