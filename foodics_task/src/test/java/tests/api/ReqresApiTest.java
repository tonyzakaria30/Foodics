
package tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ReqresApiTest {
    private int userId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Test(priority = 1)
    public void createUser() {
        String body = "{\"name\":\"Tony\",\"job\":\"Tester\"}";
        Response response = given().header("Content-Type", "application/json").body(body).post("/api/users");
        Assert.assertEquals(response.getStatusCode(), 201);
        userId = response.jsonPath().getInt("id");
    }

    @Test(priority = 2, dependsOnMethods = "createUser")
    public void getUser() {
        Response response = given().get("/api/users/" + userId);
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3, dependsOnMethods = "getUser")
    public void updateUser() {
        String body = "{\"name\":\"Tony Updated\",\"job\":\"Lead Tester\"}";
        Response response = given().header("Content-Type", "application/json").body(body).put("/api/users/" + userId);
        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
