package tests;

import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.DriverFactory;
import util.Config;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    @Step("Открыть браузер и главную страницу")
    public void setUp() {
        driver = DriverFactory.create();
        driver.manage().window().maximize();
        driver.get(Config.BASE_URL);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    @Step("Закрыть браузер")
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    protected void waitVisible(By by) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected void waitClickable(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    protected void waitUrlContains(String part) {
        wait.until(ExpectedConditions.urlContains(part));
    }
}