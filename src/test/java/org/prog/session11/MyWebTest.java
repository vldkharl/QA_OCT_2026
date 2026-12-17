package org.prog.session11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.List;

// TODO: add test to navigate to allo.ua
// TODO: search for any phone brand

public class MyWebTest {

    private WebDriver driver;

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testGoogle() {
        driver.get("https://www.google.com");

        if (driver.findElements(By.xpath(
                "//a[contains(@href, 'cookies')]")).isEmpty()) {
            System.out.println("No cookies found, proceed");
        } else {
            List<WebElement> cookieButtons = driver.findElements(
                    By.xpath("//a[contains(@href, 'cookies')]/../../../..//button"));
            cookieButtons.get(3).click();
        }

        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys("selenium demo");
        String searchText = search.getAttribute("value");

        Assert.assertEquals(searchText, "selenium demo", "Search input value is wrong!");
    }

    @Test
    public void testIframe() {
        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_button_test");
        WebElement cookiesFrame = driver.findElement(By.id("fast-cmp-iframe"));
        driver.switchTo().frame(cookiesFrame);
        WebElement acceptCookies = driver.findElement(By.className("fast-cmp-button-primary"));
        acceptCookies.click();
        driver.switchTo().defaultContent();
        System.out.println("done");
    }
}

