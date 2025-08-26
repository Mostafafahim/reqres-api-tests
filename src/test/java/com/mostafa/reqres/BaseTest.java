package com.mostafa.reqres;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath = "/api";
        RestAssured.proxy("proxy.mycompany.com", 8080);
    }



    @Step("Build a base request")
    protected RequestSpecification baseRequest() {
        return RestAssured.
                given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .relaxedHTTPSValidation();
    }
}
