package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends BasePage {

    @FindBy(name = "name")
    private WebElement nameInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[text()='Зарегистрироваться']")
    private WebElement registerButton;

    @FindBy(xpath = "//p[contains(text(),'Некорректный пароль')]")
    private WebElement shortPasswordError;

    @FindBy(xpath = "//a[text()='Войти']")
    private WebElement loginLink;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести имя: {name}")
    public void enterName(String name) {
        typeText(nameInput, name);
    }

    @Step("Ввести email: {email}")
    public void enterEmail(String email) {
        typeText(emailInput, email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        typeText(passwordInput, password);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public void clickRegisterButton() {
        clickElement(registerButton);
    }

    @Step("Проверить ошибку для короткого пароля")
    public boolean isShortPasswordErrorDisplayed() {
        waitForVisible(shortPasswordError);
        return shortPasswordError.isDisplayed();
    }

    @Step("Перейти в форму входа")
    public void clickLoginLink() {
        clickElement(loginLink);
    }

    /**
     * Открывает страницу регистрации.
     */
    @Step("Открыть форму регистрации")
    public RegisterPage open() {
        super.open("register");
        PageFactory.initElements(driver, this);
        // Возвращаем текущий объект, чтобы можно было вызывать методы цепочкой
        return this;
    }

    /**
     * Заполняет форму регистрации и отправляет её.
     *
     * @param name     имя пользователя
     * @param email    email пользователя
     * @param password пароль пользователя
     */
    @Step("Заполнить форму регистрации и отправить")
    public void fillAndSubmit(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
        clickRegisterButton();
    }

    /**
     * Выполняет регистрацию пользователя. Синоним для fillAndSubmit(), используемый в тестах.
     *
     * @param name     имя пользователя
     * @param email    email пользователя
     * @param password пароль пользователя
     */
    @Step("Зарегистрировать пользователя")
    public void register(String name, String email, String password) {
        fillAndSubmit(name, email, password);
    }

    /**
     * Проверяет, отображается ли сообщение об ошибке для короткого пароля.
     *
     * @return true, если сообщение есть, иначе false
     */
    @Step("Проверить наличие ошибки короткого пароля")
    public boolean isPasswordErrorShown() {
        try {
            waitForVisible(shortPasswordError);
            return shortPasswordError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет наличие ошибки некорректного пароля. Является алиасом для isPasswordErrorShown().
     *
     * @return true, если сообщение отображается
     */
    @Step("Проверить наличие ошибки 'Некорректный пароль'")
    public boolean isInvalidPasswordErrorVisible() {
        return isPasswordErrorShown();
    }

    /**
     * Переход со страницы регистрации на страницу логина.
     */
    @Step("Перейти на форму входа из регистрации")
    public void goToLogin() {
        clickElement(loginLink);
    }
}