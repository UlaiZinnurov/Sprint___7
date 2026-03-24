package courier;

import data.BaseApiTest;
import model.courier.CourierLogin;
import org.junit.After;
import org.junit.Before;

import static data.TestData.*;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.notNullValue;
import static steps.CourierSteps.*;

public class CourierBaseTest extends BaseApiTest {


    protected String login;
    protected String password;
    protected String firstName;

    @Before
    public void setUpCourierData() {
        login = getLogin();
        password = getPassword();
        firstName = getFirstName();
    }

    @After
    public void cleanUpCourier() {
        try {
            var response = loginCourier(new CourierLogin(login, password));

            if (response.statusCode() != HTTP_OK) return;

            int id = response.then()
                    .body("id", notNullValue())
                    .extract()
                    .path("id");

            deleteCourier(id);

        } catch (Exception ignored) {
        }
    }
}