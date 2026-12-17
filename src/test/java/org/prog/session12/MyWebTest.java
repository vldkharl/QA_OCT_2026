package org.prog.session12;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

// TODO: for allo.ua - search for iphone (or other phone)
// TODO: for first 3 phones in search: print код товару
// TODO: for first 3 phones in search: print Процесор

public class MyWebTest {

    private WebDriver driver;
    private GooglePage googlePage;

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        googlePage = new GooglePage(driver);
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testCloudFlare() throws InterruptedException {
        driver.get("https://www.cloudflare.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement acceptCookiesBtn =
                wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
        acceptCookiesBtn.click();
        WebElement signUpBtn = driver.findElement(By.partialLinkText("Start building for free"));

        Actions actions = new Actions(driver);
        actions.moveToElement(signUpBtn);
        actions.pause(Duration.ofSeconds(5));
        actions.click();
        actions.perform();
        Thread.sleep(5000);
        System.out.println("done!");
    }

    @Test
    public void js() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
    }

    @Test
    public void testGoogle() {
        googlePage.loadPage();
        if (googlePage.isCookiesFormPresent()){
            googlePage.acceptCookiesForm();
        }
        googlePage.setSearchValue("selenium demo");

        Assert.assertEquals(googlePage.getSearchValue(),
                "selenium demo", "Search input value is wrong!");
    }
}

