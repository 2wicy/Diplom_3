package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[text()='Войти']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[text()='Зарегистрироваться']")
    private WebElement registerLink;

    @FindBy(xpath = "//a[text()='Восстановить пароль']")
    private WebElement forgotPasswordLink;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести email: {email}")
    public void enterEmail(String email) {
        typeText(emailInput, email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        typeText(passwordInput, password);
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLoginButton() {
        clickElement(loginButton);
    }

    @Step("Перейти в форму регистрации")
    public void clickRegisterLink() {
        clickElement(registerLink);
    }

    @Step("Перейти в форму восстановления пароля")
    public void clickForgotPasswordLink() {
        clickElement(forgotPasswordLink);
    }

    /**
     * Открывает страницу авторизации.
     */
    @Step("Открыть страницу логина")
    public LoginPage open() {
        super.open("login");
        PageFactory.initElements(driver, this);
        // Возвращаем текущий объект для возможности метод‑чейнинга
        return this;
    }

    /**
     * Авторизоваться под переданными данными. Заполняет форму и нажимает кнопку «Войти».
     *
     * @param email    email пользователя
     * @param password пароль пользователя
     */
    @Step("Логин пользователя {email}")
    public void login(String email, String password) {
        try {
            enterEmail(email);
            enterPassword(password);
            clickLoginButton();
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // если элементы устарели (например, после перехода со страницы регистрации), переинициализируем их
            PageFactory.initElements(driver, this);
            enterEmail(email);
            enterPassword(password);
            clickLoginButton();
        }
    }

    /**
     * Переход со страницы логина на страницу регистрации.
     * Название метода подобрано под требования тестов.
     */
    @Step("Перейти на форму регистрации из логина")
    public void goToRegisterFromLogin() {
        clickElement(registerLink);
    }

    /**
     * Переход со страницы логина на страницу восстановления пароля.
     */
    @Step("Перейти на форму восстановления пароля из логина")
    public void goToForgotPassword() {
        clickElement(forgotPasswordLink);
    }
}