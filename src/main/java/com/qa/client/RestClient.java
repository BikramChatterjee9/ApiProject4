package com.qa.client;

import com.qa.constants.AuthType;
import com.qa.manager.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.util.Base64;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class RestClient {

    ResponseSpecification responseSpec200 = expect().statusCode(200);

    ResponseSpecification responseSpec201 = expect().statusCode(201);

    ResponseSpecification responseSpec400 = expect().statusCode(400);

    ResponseSpecification responseSpec204 = expect().statusCode(204);



    public RequestSpecification setupRequest(String baseURL, AuthType authType, ContentType contentType)
    {
        RequestSpecification request = given().log().all()
                .baseUri(baseURL)
                .contentType(contentType)
                .accept(contentType);

        switch (authType) {
            case BEARER_TOKEN:
                request.header("Authorization", "Bearer "+ ConfigManager.get("bearerToken"));
                break;
            case NOAUTH:
                System.out.print("No auth");
                break;
            case BASIC_AUTH:
                request.header("Authorization", "Basic "+ generateBasicAuth());
                break;
        }

        return request;
    }

    public String generateBasicAuth()
    {
        String credentials=ConfigManager.get("basicAuthName") +":" + ConfigManager.get("basicAuthPassword");
        return Base64.getEncoder().encodeToString(credentials.getBytes());

    }

    public void applyParams(RequestSpecification request, Map<String,String> queryParams,Map<String,String> pathParams)
    {
        if(queryParams!=null)
        {
            request.queryParams(queryParams);
        }
        if(pathParams!=null)
        {
            request.pathParams(pathParams);
        }
    }

    public Response get(String baseURL, String endPoint,
                        Map<String,String> queryParam,
                        Map<String,String> pathParam,
                        AuthType authType,
                        ContentType contentType)
    {
        RequestSpecification request = setupRequest(baseURL,authType,contentType);
        applyParams(request,queryParam,pathParam);
        return request.get(endPoint).then().log().all().spec(responseSpec200).extract().response();
    }

    public <T>Response post(String baseURL, String endPoint,
                        T body,
                        Map<String,String> queryParam,
                        Map<String,String> pathParam,
                        AuthType authType,
                        ContentType contentType)
    {
        RequestSpecification request = setupRequest(baseURL,authType,contentType);
        applyParams(request,queryParam,pathParam);
        return request.body(body).post(endPoint).then().log().all().spec(responseSpec201).extract().response();
    }

    public <T>Response put(String baseURL, String endPoint,
                            T body,
                            Map<String,String> queryParam,
                            Map<String,String> pathParam,
                            AuthType authType,
                            ContentType contentType)
    {
        RequestSpecification request = setupRequest(baseURL,authType,contentType);
        applyParams(request,queryParam,pathParam);
        return request.body(body).put(endPoint).then().log().all().spec(responseSpec200).extract().response();
    }

    public <T>Response patch(String baseURL, String endPoint,
                           T body,
                           Map<String,String> queryParam,
                           Map<String,String> pathParam,
                           AuthType authType,
                           ContentType contentType)
    {
        RequestSpecification request = setupRequest(baseURL,authType,contentType);
        applyParams(request,queryParam,pathParam);
        return request.body(body).patch(endPoint).then().log().all().spec(responseSpec200).extract().response();
    }

    public <T>Response delete(String baseURL, String endPoint,
                             Map<String,String> queryParam,
                             Map<String,String> pathParam,
                             AuthType authType,
                             ContentType contentType)
    {
        RequestSpecification request = setupRequest(baseURL,authType,contentType);
        applyParams(request,queryParam,pathParam);
        return request.delete(endPoint).then().log().all().spec(responseSpec204).extract().response();
    }

    public Response post(String baseURL, String endPoint, String clientId, String clientSecret, String grantType, ContentType contentType)
    {
        return RestAssured.given()
                .contentType(contentType)
                .formParam("clientId",clientId)
                .formParam("clientSecret",clientSecret)
                .formParam("grantType",grantType)
                .when()
                .post(endPoint);
    }



}
