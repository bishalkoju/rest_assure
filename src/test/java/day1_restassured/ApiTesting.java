package day1_restassured;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import  static io.restassured.matcher.RestAssuredMatchers.*;
import  static org.hamcrest.Matchers.*;
import org.json.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

public class ApiTesting {
    int id;
    @Test(priority = 1)
    public void getUser() {
        given()
                .when()
                .get("https://api.escuelajs.co/api/v1/users")
                .then()
                .statusCode(200)
                //.log().body()
                .log().cookies();
    }
    @Test(priority = 2)
    public void singleUser(){
        given()
                .when().get("https://api.escuelajs.co/api/v1/users/1")
                .then().statusCode(200)
                .log().body();
    }
    @Test(priority = 3)
    void createUserJson() {

        // Generate data
        JSONObject data = new JSONObject();

        data.put("name", "bishal Yadav");
        data.put("email", "bisjaaa@gmail.com");
        data.put("password", "987034");
        data.put("avatar", "https://picsum.photos/800");

        Response response = given() //stores the API response.
                .contentType("application/json")
                .body(data.toString())

                .when()
                .post("https://api.escuelajs.co/api/v1/users/");

        // Validation + logging
        response.then()
                .statusCode(201)
                .log().all();

        // Extract id
        id = response.jsonPath().getInt("id");
        System.out.println(id);
    }
    @Test(priority = 4)
    void createUserJsonWithHashMap() {
        HashMap<String,String> json =new HashMap<>();
        json.put("name", "bishal koju");
        json.put("email", "koju@gmail.com");
        json.put("password", "987034");
        json.put("avatar", "https://picsum.photos/800");

        Response response = given()
                .contentType("application/json").
                body(json)
                .when()
                .post("https://api.escuelajs.co/api/v1/users/");
        response.then()
                .statusCode(201)
                .log().body();
        id = response.jsonPath().getInt("id");
    }

    @Test
    public void uploadFileToCreateUser() throws FileNotFoundException {
        File jsonFile = new File("src/test/json file/test.json");
        FileReader readJsonfile = new FileReader(jsonFile);
        JSONTokener jt = new JSONTokener(readJsonfile);
        JSONObject data = new JSONObject(jt);

        given()
                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("https://api.escuelajs.co/api/v1/users/")
                .then()
                .statusCode(201)
                .log().all();
    }
    @Test
    public void arrayJsonFile() throws FileNotFoundException {
        File jsonFile = new File("src/test/json file/array.json") ;
        FileReader readJsonFile = new FileReader(jsonFile);
        JSONTokener jt = new JSONTokener(readJsonFile);
        JSONArray data = new JSONArray(jt);

        for(int i=0;i<data.length();i++){
            JSONObject jsonData = data.getJSONObject(i);
            given()
                    .contentType("application/json")
                    .body(jsonData.toString())
                    .when()
                    .post("https://api.escuelajs.co/api/v1/users/")
                    .then()
                    .statusCode(201)
                    .log().body();


        }

    }
}
