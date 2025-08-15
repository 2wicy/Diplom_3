package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage extends BasePage {
    /**
     * Кнопка «Выйти» на странице профиля.
     */
    @FindBy(xpath = "//button[text()='Выйти']")
    private WebElement logoutButton;

    /**
     * Ссылка «Конструктор» в хедере на странице профиля. На странице профиля это ссылка, а не кнопка,
     * поэтому локатор указывает на элемент, у которого текст "Конструктор".
     */
    @FindBy(xpath = "//p[text()='Конструктор'] | //a[@href='/']")
    private WebElement constructorLink;

    /**
     * Логотип Stellar Burgers в хедере, кликом по нему открывается конструктор.
     */
    @FindBy(xpath = "//div[contains(@class,'AppHeader_header__logo')]//a")
    private WebElement logoButton;

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Открывает страницу личного кабинета/профиля. Страница доступна только после авторизации.
     */
    @Step("Открыть страницу профиля")
    public ProfilePage open() {
        super.open("account/profile");
        PageFactory.initElements(driver, this);
        return this;
    }

    /**
     * Проверяет, что кнопка «Выход» отображается на странице профиля.
     *
     * @return true, если кнопка видна
     */
    @Step("Проверить, что отображается кнопка 'Выход'")
    public boolean isLogoutVisible() {
        try {
            waitForVisible(logoutButton);
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Нажимает кнопку «Выход» и тем самым выходит из аккаунта.
     */
    @Step("Нажать кнопку 'Выход' в профиле")
    public void logout() {
        clickElement(logoutButton);
    }

    /**
     * Переходит в конструктор по ссылке «Конструктор» в шапке.
     */
    @Step("Перейти в конструктор по ссылке 'Конструктор'")
    public MainPage goToConstructor() {
        clickElement(constructorLink);
        // После клика возвращаем новую страницу конструктора/главную
        return new MainPage(driver);
    }

    /**
     * Переходит в конструктор кликом по логотипу.
     */
    @Step("Клик по логотипу для перехода в конструктор")
    public MainPage clickLogo() {
        clickElement(logoButton);
        return new MainPage(driver);
    }
}