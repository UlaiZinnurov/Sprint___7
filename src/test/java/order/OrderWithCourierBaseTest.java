package order;

import model.courier.CourierCreate;
import model.courier.CourierLogin;
import org.junit.After;
import org.junit.Before;

import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.notNullValue;
import static steps.CourierSteps.*;

public class OrderWithCourierBaseTest extends OrderBaseTest {

    protected String login;
    protected String password;
    protected String firstName;

    protected Integer courierId;

    @Before
    public void setUpCourier() {
        login = getLogin();
        password = getPassword();
        firstName = getFirstName();
        courierId = null;
    }

    @After
    public void cleanUpCourier() {
        try {
            if (courierId != null) {
                deleteCourier(courierId);
            }
        } catch (Exception ignored) {
        }
    }

    protected void createAndLoginCourier() {
        createCourier(new CourierCreate(login, password, firstName))
                .then()
                .log().all()
                .statusCode(HTTP_CREATED);


        courierId = loginCourier(new CourierLogin(login, password))
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("id", notNullValue())
                .extract()
                .path("id");
    }
}