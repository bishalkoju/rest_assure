package day1_restassured;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class Fileupload {
    @BeforeMethod
    public void setup(){
        baseURI = "http://localhost:8080";
    }
    @Test
    public void singleFileUpload(){
        File myFile = new File("src/test/json file/array.json");
        given()
                .multiPart("file", myFile)
                .when()
                .post("/uploadFile")
                .then()
                .statusCode(200)
                .log().body();
    }
    @Test
    public void multipleFileUpload(){
        File myFile1 = new File("src/test/json file/array.json");
        File myFile2 = new File("src/test/json file/test.json");
        given()
                .multiPart("files",myFile1)
                .multiPart("files",myFile2)
                .when()
                .post("uploadMultipleFiles")
                .then()
                .statusCode(200)
                .log()
                .body().
                log().headers()
                .body("[0].fileName",equalTo("array.json"))
                .body("[1].fileName",equalTo("test.json"));

    }
}
