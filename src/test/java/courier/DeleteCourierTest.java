package courier;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.hamcrest.Matchers.containsString;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.CourierSteps.*;

public class DeleteCourierTest extends CourierWithCreatedCourierBaseTest {

    @Test
    @DisplayName("DELETE /courier/{id} — successful courier deletion")
    public void testDeleteCourierSuccess() {

        deleteCourier(courierId)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("ok", equalTo(true));

        courierId = null;
    }

    @Test
    @DisplayName("DELETE /courier — error when id is missing")
    public void testDeleteCourierWithoutIdReturnsError() {
        deleteCourierWithoutId()
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Not Found."));
    }

    @Test
    @DisplayName("DELETE /courier/{id} — error for nonexistent courier id")
    public void testDeleteCourierWithNonexistentIdReturnsError() {
        int nonexistentId = 999999;

        deleteCourier(nonexistentId)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", containsString("Курьера с таким id нет"));
    }
}