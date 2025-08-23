package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import util.Config;

import static io.restassured.RestAssured.given;

public class UserApi {
    @Step("Создать пользователя через API")
    public Response register(String email, String password, String name) {
        JSONObject body = new JSONObject().put("email", email).put("password", password).put("name", name);
        return given().contentType(ContentType.JSON).body(body.toString()).post(Config.API_BASE + "auth/register");
    }
    @Step("Логин пользователя через API")
    public Response login(String email, String password) {
        JSONObject body = new JSONObject().put("email", email).put("password", password);
        return given().contentType(ContentType.JSON).body(body.toString()).post(Config.API_BASE + "auth/login");
    }
    @Step("Удалить пользователя через API")
    public Response delete(String accessToken) {
        return given().header("Authorization", accessToken).delete(Config.API_BASE + "auth/user");
    }
}
