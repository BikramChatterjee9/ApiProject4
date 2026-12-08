package com.qa.basicAuth;

import com.qa.base.BaseTest;
import com.qa.constants.AuthType;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class BasicAuthTest extends BaseTest {

    @Test
    public void m1()
    {
        Response response = restClient.get(BASIC_AUTH_URL,BASIC_AUTH_END_POINT,null,null, AuthType.BASIC_AUTH, ContentType.ANY);
        System.out.println(response.prettyPrint());
    }
}
