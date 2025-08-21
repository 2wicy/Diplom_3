package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
    private final WebDriver driver;

    @FindBy(xpath = "//label[normalize-space()='Имя']/following-sibling::input")
    private WebElement nameField;

    @FindBy(xpath = "//label[normalize-space()='Email']/following-sibling::input")
    private WebElement emailField;

    @FindBy(xpath = "//label[normalize-space()='Пароль']/following-sibling::input | //input[@type='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[normalize-space()='Зарегистрироваться']")
    private WebElement registerButton;

    @FindBy(xpath = "//p[contains(@class,'input__error') and contains(.,'Некорректный пароль')]")
    private WebElement passwordError;

    @FindBy(xpath = "//a[contains(@href,'login')]")
    private WebElement loginLink;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Ввести имя: {name}")
    public void setName(String name) { nameField.sendKeys(name); }

    @Step("Ввести email: {email}")
    public void setEmail(String email) { emailField.sendKeys(email); }

    @Step("Ввести пароль")
    public void setPassword(String password) { passwordField.sendKeys(password); }

    @Step("Отправить форму регистрации")
    public void submit() { registerButton.click(); }

    @Step("Открыть форму логина со страницы регистрации")
    public void clickLoginLink() { loginLink.click(); }

    @Step("Показана ошибка некорректного пароля")
    public boolean isPasswordErrorShown() {
        try { return passwordError.isDisplayed(); } catch (Exception e) { return false; }
    }
}