package utils;

import io.restassured.response.Response;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class RequestUtils {

    private final String baseUrl;

    public RequestUtils(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    // GET request
    public Response get(String endpoint) {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .when()
                .get(endpoint)
                .then()
                .extract().response();
    }

    // GET request with path param
    public Response getById(String endpoint, int id) {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .when()
                .get(endpoint + "/" + id)
                .then()
                .extract().response();
    }

    // POST request
    public Response post(String endpoint, String body) {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract().response();
    }

    // PUT request
    public Response put(String endpoint, int id, String body) {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(endpoint + "/" + id)
                .then()
                .extract().response();
    }

    // DELETE request
    public Response delete(String endpoint, int id) {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .when()
                .delete(endpoint + "/" + id)
                .then()
                .extract().response();
    }
}
