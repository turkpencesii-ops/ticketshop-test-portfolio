package api;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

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

    @Test
    void createBookingAndGetFirstname() {
        int bookingId =
                given()
                        .baseUri(BASE_URL)
                        .contentType(ContentType.JSON)
                        .body("""
                            {
                                "firstname": "Burak",
                                "lastname": "Test",
                                "totalprice": 100,
                                "depositpaid": true,
                                "bookingdates": {
                                    "checkin": "2026-12-26",
                                    "checkout": "2026-12-27"
                                },
                                "additionalneeds": "Breakfast"
                            }
                            """)
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("bookingid");

        given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Burak"));
    }


    @Test
    @Disabled("BUG-001: API akzeptiert Buchung mit Abreise vor Ankunft (200 statt 400)")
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
                        "bookingdates": {
                            "checkout": "2026-12-26",
                            "checkin": "2026-12-27"
                        },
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

        // 1. Buchung anlegen
        int bookingId =
                given()
                        .baseUri(BASE_URL)
                        .contentType(ContentType.JSON)
                        .body("""
                            {
                                "firstname": "Burak",
                                "lastname": "Test",
                                "totalprice": 100,
                                "depositpaid": true,
                                "bookingdates": {
                                    "checkin": "2026-12-26",
                                    "checkout": "2026-12-27"
                                },
                                "additionalneeds": "Breakfast"
                            }
                            """)
                        .when()
                        .post("/booking")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("bookingid");

        // 2. Token holen
        String token = getToken();

        // 3. Buchung löschen
        given()
                .baseUri(BASE_URL)
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);

        // 4. Prüfen, dass die Buchung weg ist
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(404);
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