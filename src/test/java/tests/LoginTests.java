package tests;

import api.UserApi;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.LoginPage;
import pages.MainPage;
import util.RandomData;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Авторизация")
@Feature("Разные входы")
public class LoginTests extends BaseTest {

    private final UserApi userApi = new UserApi();
    private String email;
    private String password;
    private String name;
    private String accessToken;

    @BeforeEach
    void createUser() {
        name = RandomData.name();
        email = RandomData.email();
        password = "Secret1";
        accessToken = userApi.register(email, password, name).then().extract().path("accessToken");
        if (accessToken == null) {
            accessToken = userApi.login(email, password).then().extract().path("accessToken");
        }
    }

    @AfterEach
    void cleanup() {
        if (accessToken != null) userApi.delete(accessToken);
    }

    @Test
    @Story("Вход через кнопку 'Войти в аккаунт' на главной")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Логин с главной страницы")
    void loginFromMainButton() {
        MainPage main = new MainPage(driver);
        main.clickLoginOnMain();

        LoginPage login = new LoginPage(driver);
        login.setEmail(email);
        login.setPassword(password);
        login.submit();

        assertLoggedIn();
    }

    @Test
    @Story("Вход через 'Личный кабинет'")
    @DisplayName("Логин через кнопку 'Личный кабинет'")
    void loginFromProfileLink() {
        MainPage main = new MainPage(driver);
        main.clickProfile();

        LoginPage login = new LoginPage(driver);
        login.setEmail(email);
        login.setPassword(password);
        login.submit();

        assertLoggedIn();
    }

    @Test
    @Story("Вход через форму регистрации")
    @DisplayName("Логин из Registration через ссылку 'Войти'")
    void loginFromRegisterForm() {
        driver.get(util.Config.BASE_URL + "register");
        pages.RegisterPage reg = new pages.RegisterPage(driver);
        reg.clickLoginLink();

        LoginPage login = new LoginPage(driver);
        login.setEmail(email);
        login.setPassword(password);
        login.submit();

        assertLoggedIn();
    }

    @Test
    @Story("Вход через форму восстановления пароля")
    @DisplayName("Логин из Forgot Password")
    void loginFromForgotPasswordForm() {
        MainPage main = new MainPage(driver);
        main.clickLoginOnMain();

        LoginPage login = new LoginPage(driver);
        login.clickForgotPassword();

        By loginLink = By.xpath("//a[normalize-space()='Войти']");
        waitClickable(loginLink);
        driver.findElement(loginLink).click();

        login.setEmail(email);
        login.setPassword(password);
        login.submit();

        assertLoggedIn();
    }

    @Step("Проверка, что пользователь авторизован (виден 'Личный Кабинет')")
    void assertLoggedIn() {
        By profile = By.xpath("//a[contains(@href,'/account')] | //p[normalize-space()='Личный Кабинет']");
        waitVisible(profile);
        assertTrue(driver.findElements(profile).size() > 0, "Ожидалось, что после логина будет виден Личный кабинет");
    }
}