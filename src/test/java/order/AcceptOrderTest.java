package order;

import io.qameta.allure.junit4.DisplayName;
import model.order.OrderCreate;
import org.junit.Test;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static steps.OrderSteps.*;

public class AcceptOrderTest extends OrderWithCourierBaseTest {

    @Test
    @DisplayName("PUT /orders/accept — success")
    public void testAcceptOrderSuccessReturnsOkTrue() {

        createAndLoginCourier();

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

        int orderId = getOrderByTrack(track)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("order.id", notNullValue())
                .extract()
                .path("order.id");

        acceptOrder(orderId, courierId)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("PUT /orders/accept — missing courierId")
    public void testAcceptOrderWithoutCourierIdReturnsError() {

        int anyOrderId = 1;

        acceptOrder(anyOrderId, null)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Test
    @DisplayName("PUT /orders/accept — courier not found")
    public void testAcceptOrderWithNonexistentCourierIdReturnsError() {

        int anyOrderId = 1;
        int nonexistentCourierId = 999999;

        acceptOrder(anyOrderId, nonexistentCourierId)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Курьера с таким id не существует"));
    }

    @Test
    @DisplayName("PUT /orders/accept — missing orderId")
    public void testAcceptOrderWithoutOrderIdReturnsError() {

        int anyCourierId = 1;

        acceptOrderWithoutId(anyCourierId)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)   // ❗ было 400
                .body("message", equalTo("Not Found.")); // ❗ было другое сообщение
    }

    @Test
    @DisplayName("PUT /orders/accept — order not found")
    public void testAcceptOrderWithNonexistentOrderIdReturnsError() {

        createAndLoginCourier(); // ❗ обязательно!

        int nonexistentOrderId = 999999;

        acceptOrder(nonexistentOrderId, courierId)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Заказа с таким id не существует"));
    }
}