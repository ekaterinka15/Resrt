import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;

public class RestTest {


    @Test
    void createFood() {

        ValidatableResponse response = given()
                .baseUri("http://localhost:8080")
                .log().all()
                .contentType(ContentType.JSON)

                .body("{ \"name\": \"Картофель\", \"type\": \"VEGETABLE\", \"exotic\": false }")
                .when()
                .post("/api/food")
                .then()
                .log().all()
                .statusCode(200);

        given()
                .log().all()
                .baseUri("http://localhost:8080")
                .accept(ContentType.JSON)
                .when()
                .get("/api/food")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", hasItem("Картофель"));


    }
}

