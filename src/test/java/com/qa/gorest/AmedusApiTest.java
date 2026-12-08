package com.qa.gorest;

import com.qa.base.BaseTest;
import com.qa.manager.ConfigManager;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmedusApiTest extends BaseTest {

//    @BeforeMethod
//    public void m1()
//    {
//        Response response = restClient.post(AMEDUS_BASE_URL,AMEDUS_END_POINT,
//                ConfigManager.get("clientId"),
//                ConfigManager.get("clientSecret"),
//                ConfigManager.get("grantType"),
//                ContentType.JSON);
//
//        response.jsonPath().getString("token");
//    }
}
