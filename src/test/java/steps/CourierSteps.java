package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.courier.CourierCreate;
import model.courier.CourierLogin;

import static io.restassured.RestAssured.given;


public class CourierSteps {

    private static final String CREATE_PATH = "/api/v1/courier";

    private static final String COURIER_PATH = "/api/v1/courier/login";

    private static final String DELETE_PATH = "/api/v1/courier";
    @Step("Создание курьера")
    public static Response createCourier(CourierCreate courier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(CREATE_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Логин курьера")
    public static Response loginCourier(CourierLogin loginBody) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(loginBody)
                .when()
                .post(COURIER_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Удаление курьера")
    public static Response deleteCourier(int id) {
        return given()
                .log().all()
                .when()
                .delete(DELETE_PATH + "/" + id)
                .then()
                .extract()
                .response();
    }
    @Step("Удаление курьера без id")
    public static Response deleteCourierWithoutId() {
        return given()
                .log().all()
                .when()
                .delete(DELETE_PATH)   // DELETE /api/v1/courier
                .then()
                .extract()
                .response();
    }

}