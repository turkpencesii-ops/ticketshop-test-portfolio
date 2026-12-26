package api;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

class BookingApiTest {

    private static final String BASE_URL = "https://restful-booker.herokuapp.com";

    @Test
    void getAllBookingsReturns200() {
        given()
                .baseUri(BASE_URL)
                .when()
                          .get("/booking")
                .then()
                          .statusCode(200);
        ;
    }
}