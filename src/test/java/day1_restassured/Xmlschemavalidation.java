package day1_restassured;

import io.restassured.matcher.RestAssuredMatchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Xmlschemavalidation {
    @Test
    public void xmlvalidation(){
        given()
                .when()
                .get("https://www.w3schools.com/xml/simple.xml")
                .then()
                .assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("xmlschema.xsd"));
    }
}
