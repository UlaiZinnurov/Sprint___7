package data;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.junit.BeforeClass;

import static data.TestData.BASE_URI;


public class BaseApiTest {

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = BASE_URI;

        RestAssured.filters(new AllureRestAssured());
    }
}