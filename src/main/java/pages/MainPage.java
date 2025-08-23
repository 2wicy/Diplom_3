package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage {
    private final WebDriver driver;

    @FindBy(xpath = "//button[.//text()='Войти в аккаунт' or normalize-space()='Войти в аккаунт']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[contains(@href,'/account')] | //p[normalize-space()='Личный Кабинет']")
    private WebElement profileButton;

    @FindBy(xpath = "//p[normalize-space()='Конструктор']")
    private WebElement constructorLink;

    @FindBy(css = "div.AppHeader_header__logo__2D0X2 a, header a[href='/']")
    private WebElement headerLogo;

    // Вкладки: устойчиво ищем контейнер с классом tab_tab, где внутри есть нужный span
    private final By bunsTab = By.xpath("//*[contains(@class,'tab_tab')][.//span[normalize-space()='Булки']]");
    private final By saucesTab = By.xpath("//*[contains(@class,'tab_tab')][.//span[normalize-space()='Соусы']]");
    private final By toppingsTab = By.xpath("//*[contains(@class,'tab_tab')][.//span[normalize-space()='Начинки']]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Нажать 'Войти в аккаунт' на главной")
    public void clickLoginOnMain() { loginButton.click(); }

    @Step("Открыть личный кабинет через шапку")
    public void clickProfile() { profileButton.click(); }

    @Step("Перейти в Конструктор")
    public void clickConstructor() { constructorLink.click(); }

    @Step("Клик по логотипу Stellar Burgers")
    public void clickLogo() { headerLogo.click(); }

    @Step("Перейти на вкладку Булки")
    public void clickBunsTab() { driver.findElement(bunsTab).click(); }

    @Step("Перейти на вкладку Соусы")
    public void clickSaucesTab() { driver.findElement(saucesTab).click(); }

    @Step("Перейти на вкладку Начинки")
    public void clickToppingsTab() { driver.findElement(toppingsTab).click(); }

    private boolean isActive(By tabLocator) {
        WebElement el = driver.findElement(tabLocator);
        String cls = el.getAttribute("class");
        if (cls != null && cls.toLowerCase().contains("current")) return true;
        String aria = el.getAttribute("aria-selected");
        return "true".equalsIgnoreCase(aria);
    }

    @Step("Вкладка Булки активна")
    public boolean isBunsActive() { return isActive(bunsTab); }

    @Step("Вкладка Соусы активна")
    public boolean isSaucesActive() { return isActive(saucesTab); }

    @Step("Вкладка Начинки активна")
    public boolean isToppingsActive() { return isActive(toppingsTab); }
}