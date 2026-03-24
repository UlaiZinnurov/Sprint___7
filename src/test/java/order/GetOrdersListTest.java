package order;

import data.BaseApiTest;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_NOT_FOUND;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.OrderSteps.getOrdersList;
import static steps.OrderSteps.getOrdersListByCourierId;

public class GetOrdersListTest extends BaseApiTest {

    @Test
    @DisplayName("GET /orders — get orders list (success)")
    public void testGetOrdersListReturnsOrdersArray() {


        getOrdersList()
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("orders", notNullValue());
    }

    @Test
    @DisplayName("GET /orders — nonexistent courierId returns 404")
    public void testGetOrdersListWithNonexistentCourierIdReturnsError() {


        int nonexistentCourierId = 999999;

        getOrdersListByCourierId(nonexistentCourierId)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Курьер с идентификатором " + nonexistentCourierId + " не найден"));
    }
}