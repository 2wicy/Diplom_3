package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordPage extends BasePage {
    /**
     * Ссылка на страницу логина, расположенная внизу формы восстановления пароля.
     */
    @FindBy(xpath = "//a[@href='/login']")
    private WebElement loginLink;

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Открывает страницу восстановления пароля.
     */
    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        super.open("forgot-password");
        PageFactory.initElements(driver, this);
        return this;
    }

    /**
     * Переход со страницы восстановления пароля на страницу логина.
     */
    @Step("Перейти на страницу логина со страницы восстановления")
    public void goToLogin() {
        clickElement(loginLink);
    }
}