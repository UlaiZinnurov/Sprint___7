package order;

import io.qameta.allure.junit4.DisplayName;
import model.order.OrderCreate;
import org.junit.Test;
import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.OrderSteps.*;

public class GetOrderByTrackTest extends OrderBaseTest {

    @Test
    @DisplayName("GET /orders/track — get order by track (success)")
    public void testGetOrderByTrackSuccessReturnsOrderObject() {


        OrderCreate order = new OrderCreate(
                getOrderFirstName(),
                getOrderLastName(),
                getOrderAddress(),
                getOrderMetroStation(),
                getOrderPhone(),
                getOrderRentTime(),
                getOrderDeliveryDate(),
                getOrderComment(),
                null
        );
        track = createOrder(order)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue())
                .extract()
                .path("track");

        getOrderByTrack(track)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("order", notNullValue());
    }

    @Test
    @DisplayName("GET /orders/track — without track returns 400")
    public void testGetOrderWithoutTrackReturnsError() {


        getOrderWithoutTrack()
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("GET /orders/track — nonexistent track returns 404")
    public void testGetOrderWithNonexistentTrackReturnsError() {


        int nonexistentTrack = 99999999;

        getOrderByTrack(nonexistentTrack)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Заказ не найден"));
    }
}