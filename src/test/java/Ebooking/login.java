package Ebooking;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class login {
    String token;
    @BeforeMethod
    public void setUp(){
        baseURI = "https://testapi.ebookingnepal.com/api/v1/";
    }
    @Test(priority = 1)
    public void validLogin(){
        JSONObject data = new JSONObject();
        data.put("email","bishalkoju69@gmail.com");
        data.put("isOwner",false);
        data.put("isSuperAdmin",false);
        data.put("isUser",true);
        data.put("password","Bishal@123456");
        Response response= given()

                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("/auth/login");

                response.then()
                .statusCode(201)
                .log().body().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("ebnLoginSchema.json"));
                token = response.jsonPath().getString("data.token");
        System.out.println(token);
    }
    @Test(priority = 2,dependsOnMethods = "validLogin")
    public void userdetails(){
        System.out.println("token:"+token);
        given()
                .header("Content-Type","application/json")
                .header("Authorization","Bearer "+token)
                .when()
                .get("/user/me")
                .then()
                .log().body()
                .statusCode(200);
    }
    @Test(priority = 3,dependsOnMethods = "validLogin")
    public void Add_To_Favourites_Test() {

        JSONObject payload = new JSONObject();

        payload.put("propertyId", "4a0ba0c0-5d98-4c05-85ae-26159d074b45");

        Response response = given()
                .header("Authorization", "Bearer " +token)
                .header("Content-Type", "application/json")
                .body(payload.toString())

                .when()
                .post("/favourites/toggle");

        response.then()
                .statusCode(201)

                // validate message
                .body("message", equalTo("Created Successfully..!"))

                .log().body();
    }
}

