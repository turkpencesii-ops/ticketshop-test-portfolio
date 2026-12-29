package api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class BookingApiTest {

    private static final String BASE_URL = "https://restful-booker.herokuapp.com";

    private static final String BOOKING_JSON = """
            {
              "firstname": "Burak",
              "lastname": "Test",
              "totalprice": 100,
              "depositpaid": true,
              "bookingdates": { "checkin": "2026-12-26", "checkout": "2026-12-27" },
              "additionalneeds": "Breakfast"
            }
            """;

    // ---------- Tests ----------

    @Test
    void getAllBookingsReturns200() {
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking")
                .then()
                .statusCode(200);
    }

    @Test
    void createBookingAndGetFirstname() {
        int bookingId = createBooking();

        given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Burak"));
    }

    @Disabled("BUG-001: API akzeptiert Buchung mit Abreise vor Ankunft (200 statt 400)")
    @Test
    void bookingWithCheckoutBeforeCheckinReturns400() {
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body("""
                        {
                          "firstname": "Burak",
                          "lastname": "Test",
                          "totalprice": 100,
                          "depositpaid": true,
                          "bookingdates": { "checkin": "2027-01-13", "checkout": "2027-01-11" },
                          "additionalneeds": "Breakfast"
                        }
                        """)
                .when()
                .post("/booking")
                .then()
                .statusCode(400);
    }

    @Test
    void deleteBookingWithToken() {
        int bookingId = createBooking();
        String token = getToken();

        given()
                .baseUri(BASE_URL)
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);   // API liefert 201 statt 204 (Abweichung von REST-Konvention)

        given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(404);
    }

    // ---------- Hilfsmethoden ----------

    private int createBooking() {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(BOOKING_JSON)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");
    }

    private String getToken() {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body("""
                            {
                              "username": "admin",
                              "password": "password123"
                            }
                            """)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}