package tests;

import api.UserApi;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.LoginPage;
import pages.MainPage;
import pages.ProfilePage;
import util.RandomData;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Навигация и выход")
@Feature("Профиль и конструктор")
public class ProfileAndNavigationTests extends BaseTest {

    private final UserApi userApi = new UserApi();
    private String email;
    private String password;
    private String name;
    private String accessToken;

    @BeforeEach
    void createUserAndLogin() {
        name = RandomData.name();
        email = RandomData.email();
        password = "Secret1";
        accessToken = userApi.register(email, password, name).then().extract().path("accessToken");
        if (accessToken == null) {
            accessToken = userApi.login(email, password).then().extract().path("accessToken");
        }

        MainPage main = new MainPage(driver);
        main.clickLoginOnMain();
        LoginPage login = new LoginPage(driver);
        login.setEmail(email);
        login.setPassword(password);
        login.submit();

        // дождаться признака авторизации
        waitVisible(By.xpath("//a[contains(@href,'/account')] | //p[normalize-space()='Личный Кабинет']"));
    }

    @AfterEach
    void cleanup() {
        if (accessToken != null) userApi.delete(accessToken);
    }

    @Test
    @Story("Переход в личный кабинет")
    @DisplayName("Открывается профиль по клику 'Личный кабинет'")
    void goToProfile() {
        MainPage main = new MainPage(driver);
        main.clickProfile();
        // ждём url и/или кнопку выхода
        waitUrlContains("/account");
        waitVisible(By.xpath("//button[normalize-space()='Выйти' or normalize-space()='Выход']"));
        assertTrue(driver.getCurrentUrl().contains("/account"), "Ожидалась страница профиля");
    }

    @Test
    @Story("Переходы из профиля в конструктор")
    @DisplayName("Переход по 'Конструктор' и по логотипу")
    void backToConstructorFromProfile() {
        MainPage main = new MainPage(driver);
        main.clickProfile();
        waitUrlContains("/account");

        ProfilePage profile = new ProfilePage(driver);
        profile.goToConstructor();
        waitUrlContains("//"); // любая главная
        assertTrue(driver.getCurrentUrl().startsWith(util.Config.BASE_URL), "Ожидалась главная страница конструктора");

        main.clickProfile();
        waitUrlContains("/account");
        profile.clickLogo();
        waitUrlContains("//");
        assertTrue(driver.getCurrentUrl().startsWith(util.Config.BASE_URL), "Ожидалась главная после клика по логотипу");
    }

    @Test
    @Story("Выход из аккаунта")
    @DisplayName("Выйти по кнопке 'Выйти' в профиле")
    void logoutFromProfile() {
        MainPage main = new MainPage(driver);
        main.clickProfile();
        waitUrlContains("/account");

        ProfilePage profile = new ProfilePage(driver);
        waitVisible(By.xpath("//button[normalize-space()='Выйти' or normalize-space()='Выход']"));
        profile.logout();

        // после выхода должна появиться возможность логина
        waitVisible(By.xpath("//button[normalize-space()='Войти'] | //button[normalize-space()='Войти в аккаунт']"));
        assertTrue(driver.getPageSource().contains("Войти"));
    }
}