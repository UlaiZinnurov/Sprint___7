package courier;

import model.courier.CourierCreate;
import model.courier.CourierLogin;
import org.junit.After;
import org.junit.Before;

import static steps.CourierSteps.*;

public class CourierWithCreatedCourierBaseTest extends CourierBaseTest {

    protected Integer courierId;

    @Before
    public void createCourierBeforeEachTest() {

        createCourier(new CourierCreate(login, password, firstName));

        courierId = loginCourier(new CourierLogin(login, password))
                .then()
                .extract()
                .path("id");
    }

    @After
    public void deleteCourierAfterEachTest() {
        if (courierId != null) {
            deleteCourier(courierId);
        }
    }
}