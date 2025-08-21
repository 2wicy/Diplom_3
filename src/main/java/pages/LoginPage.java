package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private final WebDriver driver;

    @FindBy(xpath = "//input[@name='email' or @name='name' or @type='text']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[normalize-space()='Войти']")
    private WebElement loginSubmit;

    @FindBy(xpath = "//a[contains(@href,'register')]")
    private WebElement registerLink;

    @FindBy(xpath = "//a[contains(@href,'forgot-password')]")
    private WebElement forgotPasswordLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) { emailField.sendKeys(email); }

    @Step("Ввести пароль")
    public void setPassword(String password) { passwordField.sendKeys(password); }

    @Step("Нажать кнопку Войти")
    public void submit() { loginSubmit.click(); }

    @Step("Открыть форму регистрации со страницы логина")
    public void clickRegisterLink() { registerLink.click(); }

    @Step("Открыть форму восстановления пароля")
    public void clickForgotPassword() { forgotPasswordLink.click(); }
}