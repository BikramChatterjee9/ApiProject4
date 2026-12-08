package com.qa.gorest;

import com.qa.base.BaseTest;
import com.qa.constants.AuthType;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

public class GetUserTest extends BaseTest {

@Test
    public void getAllUsers()
{
    Response response = restClient.get(GO_REST_BASE_URL,GO_REST_END_POINT,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
    Assert.assertEquals(response.statusCode(),200);
    Assert.assertTrue(response.statusLine().contains("OK"));
}

@Test
    public void getUsersQuery()
{
    HashMap<String,String> hm = new HashMap<>();
    hm.put("name","Uma Bose");
    Response response = restClient.get(GO_REST_BASE_URL,GO_REST_END_POINT,hm,null, AuthType.BEARER_TOKEN, ContentType.JSON);
    Assert.assertEquals(response.statusCode(),200);
    Assert.assertTrue(response.statusLine().contains("OK"));
    JsonPath js = response.jsonPath();
    String actualName = js.getString("name");
    System.out.print(actualName);
}


}
