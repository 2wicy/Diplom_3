package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {
    private final WebDriver driver;

    @FindBy(xpath = "//button[normalize-space()='Выйти' or normalize-space()='Выход']")
    private WebElement logoutButton;

    @FindBy(xpath = "//p[normalize-space()='Конструктор']")
    private WebElement constructorLink;

    @FindBy(css = "div.AppHeader_header__logo__2D0X2 a, header a[href='/']")
    private WebElement headerLogo;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Выйти из аккаунта")
    public void logout() { logoutButton.click(); }

    @Step("Перейти в Конструктор из личного кабинета")
    public void goToConstructor() { constructorLink.click(); }

    @Step("Клик по логотипу в личном кабинете")
    public void clickLogo() { headerLogo.click(); }
}