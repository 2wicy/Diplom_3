package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends BasePage {

    /**
     * Вкладка «Булки» в конструкторе ингредиентов.
     */
    @FindBy(xpath = "//span[text()='Булки']/..")
    private WebElement bunsTab;

    /**
     * Вкладка «Соусы» в конструкторе ингредиентов.
     */
    @FindBy(xpath = "//span[text()='Соусы']/..")
    private WebElement saucesTab;

    /**
     * Вкладка «Начинки» в конструкторе ингредиентов.
     */
    @FindBy(xpath = "//span[text()='Начинки']/..")
    private WebElement fillingsTab;

    /**
     * Кнопка «Войти в аккаунт» на главной странице.
     */
    @FindBy(xpath = "//button[text()='Войти в аккаунт']")
    private WebElement loginButton;

    /**
     * Ссылка «Личный Кабинет» в шапке сайта.
     */
    @FindBy(xpath = "//a[@href='/account']")
    private WebElement personalCabinetLink;

    public MainPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Открывает главную страницу сайта.
     */
    @Step("Открыть главную страницу")
    public MainPage open() {
        // baseUrl уже содержит закрывающий слеш, поэтому передаём пустую строку
        super.open("");
        // после загрузки страницы переинициализируем элементы на случай, если объект был создан раньше
        PageFactory.initElements(driver, this);
        // Возвращаем текущий объект для возможности чейнинга
        return this;
    }

    /**
     * Клик по кнопке «Войти в аккаунт».
     */
    @Step("Нажать кнопку 'Войти в аккаунт'")
    public void clickLoginAccount() {
        clickElement(loginButton);
    }

    /**
     * Клик по кнопке «Войти в аккаунт». Метод с более лаконичным названием, используемым в тестах.
     */
    @Step("Нажать кнопку 'Войти'")
    public void clickLogin() {
        clickElement(loginButton);
    }

    /**
     * Клик по ссылке «Личный Кабинет» в шапке.
     */
    @Step("Нажать 'Личный Кабинет' в шапке")
    public void clickPersonalCabinet() {
        clickElement(personalCabinetLink);
    }

    /**
     * Переход в личный кабинет (страницу профиля). В тестах используется название goToPersonalAccount().
     */
    @Step("Перейти в личный кабинет")
    public void goToPersonalAccount() {
        clickElement(personalCabinetLink);
    }

    /**
     * Переход в раздел «Булки».
     */
    @Step("Перейти в раздел 'Булки'")
    public void clickBunsSection() {
        clickElement(bunsTab);
    }

    /**
     * Открыть вкладку «Булки». Используется в тестах под названием openBuns().
     */
    @Step("Открыть вкладку 'Булки'")
    public void openBuns() {
        clickElement(bunsTab);
    }

    /**
     * Переход в раздел «Соусы».
     */
    @Step("Перейти в раздел 'Соусы'")
    public void clickSaucesSection() {
        clickElement(saucesTab);
    }

    /**
     * Открыть вкладку «Соусы». Используется в тестах под названием openSauces().
     */
    @Step("Открыть вкладку 'Соусы'")
    public void openSauces() {
        clickElement(saucesTab);
    }

    /**
     * Переход в раздел «Начинки».
     */
    @Step("Перейти в раздел 'Начинки'")
    public void clickFillingsSection() {
        clickElement(fillingsTab);
    }

    /**
     * Открыть вкладку «Начинки». Используется в тестах под названием openFillings().
     */
    @Step("Открыть вкладку 'Начинки'")
    public void openFillings() {
        clickElement(fillingsTab);
    }

    /**
     * Проверяет, что одна из вкладок конструктора активна (имеет CSS‑класс "current").
     *
     * @return true, если активная вкладка найдена
     */
    @Step("Проверить, что активная вкладка конструктора отображается")
    public boolean isActiveTabVisible() {
        String bunsClass = bunsTab.getAttribute("class");
        String saucesClass = saucesTab.getAttribute("class");
        String fillingsClass = fillingsTab.getAttribute("class");
        return (bunsClass != null && bunsClass.contains("current"))
                || (saucesClass != null && saucesClass.contains("current"))
                || (fillingsClass != null && fillingsClass.contains("current"));
    }
}