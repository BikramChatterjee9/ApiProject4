package com.qa.gorest;

import com.qa.base.BaseTest;
import com.qa.constants.AuthType;
import com.qa.pojo.UsersPojo;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.qa.utility.EmailUtils.generateEmail;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteUserTest extends BaseTest {

    @Test
    public void deleteUser()
    {
        UsersPojo usersPojo = new UsersPojo("Priyanka",generateEmail(),"female","active");
        Response createUserResponse = restClient.post(GO_REST_BASE_URL,GO_REST_END_POINT,usersPojo,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(createUserResponse.statusCode(),201);
        JsonPath js = createUserResponse.jsonPath();
        String userId = js.getString("id");

        Response deleteUserResponse =restClient.delete(GO_REST_BASE_URL,GO_REST_END_POINT+"/"+userId,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);

        System.out.println(deleteUserResponse);


    }
}
