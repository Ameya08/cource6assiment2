package api;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/medicare";
    }

    @Test
    public void allProducts_returns200() {
        given()
        .when().get("/show/all/products")
        .then().statusCode(200);
    }

    @Test
    public void category2_containsAnalgesics() {
        given()
        .when().get("/show/category/2/products")
        .then().statusCode(200)
              .body(containsString("Analgesics"));
    }
}
