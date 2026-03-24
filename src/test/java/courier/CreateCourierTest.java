package courier;

import io.qameta.allure.junit4.DisplayName;
import model.courier.CourierCreate;
import org.junit.Test;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.matchers.JUnitMatchers.containsString;
import static steps.CourierSteps.*;

public class CreateCourierTest extends CourierBaseTest {

    @Test
    @DisplayName("POST /courier — successful courier creation")
    public void testCourierCanBeCreated() {

        CourierCreate courier = new CourierCreate(login, password, firstName);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("POST /courier — cannot create duplicate courier")
    public void testCannotCreateTwoIdenticalCouriers() {
        CourierCreate courier = new CourierCreate(login, password, firstName);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CONFLICT)
                .body("message", containsString("Этот логин уже используется"));
    }

    @Test
    @DisplayName("POST /courier — cannot create courier without login")
    public void testCannotCreateCourierWithoutLogin() {
        CourierCreate courier = new CourierCreate(null, password, firstName);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("POST /courier — cannot create courier without password")
    public void testCannotCreateCourierWithoutPassword() {
        CourierCreate courier = new CourierCreate(login, null, firstName);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
}