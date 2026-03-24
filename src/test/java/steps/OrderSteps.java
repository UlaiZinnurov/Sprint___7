package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.order.OrderCreate;

import static io.restassured.RestAssured.given;


public class OrderSteps {

    private static final String CREATE_ORDER_PATH = "/api/v1/orders";
    private static final String ORDERS_PATH = "/api/v1/orders";

    @Step("Создание заказа")
    public static Response createOrder(OrderCreate orderBody) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(orderBody)
                .when()
                .post(CREATE_ORDER_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Получение списка заказов без фильтров")
    public static Response getOrdersList() {
        return given()
                .log().all()
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Получение списка заказов по courierId = {courierId}")
    public static Response getOrdersListByCourierId(int courierId) {
        return given()
                .log().all()
                .queryParam("courierId", courierId)
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract()
                .response();
    }

    @Step("Принять заказ: orderId={orderId}, courierId={courierId}")
    public static Response acceptOrder(int orderId, Integer courierId) {

        var req = given()
                .log().all();

        if (courierId != null) {
            req = req.queryParam("courierId", courierId);
        }

        return req
                .when()
                .put("/api/v1/orders/accept/" + orderId)
                .then()
                .extract()
                .response();
    }

    @Step("Получить заказ по track={track}")
    public static Response getOrderByTrack(int track) {
        return given()
                .log().all()
                .queryParam("t", track)
                .when()
                .get("/api/v1/orders/track")
                .then()
                .extract()
                .response();
    }

    @Step("Принять заказ без orderId, courierId={courierId}")
    public static Response acceptOrderWithoutId(Integer courierId) {

        var req = given()
                .log().all();


        if (courierId != null) {
            req = req.queryParam("courierId", courierId);
        }


        return req
                .when()
                .put("/api/v1/orders/accept")
                .then()
                .extract()
                .response();
    }

    @Step("Получить заказ без track")
    public static Response getOrderWithoutTrack() {
        return given()
                .log().all()
                .when()
                .get("/api/v1/orders/track")
                .then()
                .extract()
                .response();
    }

    public static io.restassured.response.Response cancelOrder(int track) {
        return io.restassured.RestAssured
                .given()
                .log().all()
                .when()
                .put("/api/v1/orders/cancel?track=" + track);
    }
}