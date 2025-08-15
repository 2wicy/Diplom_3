package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    /**
     * Базовый URL приложения. Все страницы строятся относительно этого адреса.
     */
    protected final String baseUrl = "https://stellarburgers.nomoreparties.site/";

    /**
     * Экземпляр {@link WebDriver} для работы со страницами.
     */
    protected WebDriver driver;

    /**
     * Таймаут ожиданий по умолчанию. Сайт загружается достаточно медленно, поэтому 10 секунд — оптимальный запас.
     */
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /**
     * Открывает страницу по относительному пути от базового URL.
     * Например, {@code open("login")} откроет {@code https://stellarburgers.nomoreparties.site/login}.
     * Если передать пустую строку или {@code null}, будет открыт базовый адрес.
     *
     * @param path относительный путь без начального слеша
     */
    protected void open(String path) {
        if (path == null || path.isEmpty()) {
            driver.get(baseUrl);
        } else {
            driver.get(baseUrl + path);
        }
    }

    /**
     * Явное ожидание отображения элемента на странице.
     *
     * @param element веб‑элемент, появление которого ожидаем
     */
    protected void waitForVisible(WebElement element) {
        new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Явное ожидание кликабельности элемента на странице.
     *
     * @param element веб‑элемент, кликабельности которого ожидаем
     */
    protected void waitForClickable(WebElement element) {
        new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Кликает по элементу после ожидания его кликабельности.
     *
     * @param element веб‑элемент, по которому следует кликнуть
     */
    protected void clickElement(WebElement element) {
        waitForClickable(element);
        element.click();
    }

    /**
     * Вводит текст в поле ввода. Перед вводом поле очищается.
     *
     * @param element веб‑элемент, в который вводится текст
     * @param text    текст для ввода
     */
    protected void typeText(WebElement element, String text) {
        waitForVisible(element);
        element.clear();
        element.sendKeys(text);
    }
}