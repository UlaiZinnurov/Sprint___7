package order;

import data.BaseApiTest;
import org.junit.After;

import static steps.OrderSteps.cancelOrder;

public class OrderBaseTest extends BaseApiTest {


    protected Integer track;

    @After
    public void cancelOrderAfterTest() {

        try {
            if (track != null) {
                cancelOrder(track);
            }
        } catch (Exception ignored) {
        }
    }
}