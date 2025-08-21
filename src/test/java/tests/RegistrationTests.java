package tests;

import api.UserApi;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.RegisterPage;
import util.RandomData;
import util.Config;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Регистрация")
@Feature("Форма регистрации")
public class RegistrationTests extends BaseTest {

    private final UserApi userApi = new UserApi();
    private String email;
    private String password;
    private String name;
    private String accessToken;

    @AfterEach
    void cleanup() {
        if (accessToken != null) userApi.delete(accessToken);
    }

    @Test
    @Story("Успешная регистрация нового пользователя")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Регистрация проходит успешно (редирект на логин)")
    void successfulRegistration() {
        driver.get(Config.BASE_URL + "register");
        RegisterPage reg = new RegisterPage(driver);

        name = RandomData.name();
        email = RandomData.email();
        password = "Secret1";

        reg.setName(name);
        reg.setEmail(email);
        reg.setPassword(password);
        reg.submit();

        // Ждём переход на страницу логина
        waitUrlContains("login");
        assertTrue(driver.getCurrentUrl().contains("login"), "Ожидался переход на страницу логина после регистрации");

        // Получаем токен через API, чтобы удалить пользователя
        accessToken = userApi.login(email, password).then().extract().path("accessToken");
        assertTrue(accessToken != null && accessToken.startsWith("Bearer"));
    }

    @Test
    @Story("Ошибка при коротком пароле")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Сообщение об ошибке при пароле < 6 символов")
    void invalidPasswordError() {
        driver.get(Config.BASE_URL + "register");
        RegisterPage reg = new RegisterPage(driver);

        reg.setName(RandomData.name());
        reg.setEmail(RandomData.email());
        reg.setPassword("12345");
        reg.submit();

        // Ждём отображения ошибки
        waitVisible(By.xpath("//p[contains(@class,'input__error') and contains(.,'Некорректный пароль')]"));
        assertTrue(reg.isPasswordErrorShown(), "Должна отображаться ошибка о некорректном пароле");
    }
}