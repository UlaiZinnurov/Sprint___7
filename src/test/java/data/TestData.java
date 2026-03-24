package data;

import com.github.javafaker.Faker;

public class TestData {

    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";

    private static final Faker faker = new Faker();


    public static String getLogin() {
        return faker.name().lastName() + faker.regexify("[0-9]{6}");
    }

    public static String getPassword() {
        return faker.regexify("[0-9]{6}");
    }

    public static String getFirstName() {
        return faker.name().firstName();
    }
    public static String getOrderFirstName() {
        return faker.name().firstName();
    }

    public static String getOrderLastName() {
        return faker.name().lastName();
    }

    public static String getOrderAddress() {
        return faker.address().streetAddress();
    }

    public static String getOrderMetroStation() {

        return String.valueOf(faker.number().numberBetween(1, 10));
    }

    public static String getOrderPhone() {
        return "+7" + faker.number().digits(10);
    }

    public static int getOrderRentTime() {
        return faker.number().numberBetween(1, 10);
    }

    public static String getOrderDeliveryDate() {
        return java.time.LocalDate.now().plusDays(1).toString();
    }

    public static String getOrderComment() {
        return "Test comment";
    }
}