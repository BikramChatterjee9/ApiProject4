package com.qa.gorest;

import com.qa.base.BaseTest;
import com.qa.constants.AuthType;
import com.qa.pojo.UsersPojo;
import com.qa.utility.JsonUtils;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.qa.utility.EmailUtils.generateEmail;

public class CreateUserTest extends BaseTest {

    @Test
    public void createOneUser()
    {
        UsersPojo usersPojo = new UsersPojo("Priyanka",generateEmail(),"female","active");
        Response response = restClient.post(GO_REST_BASE_URL,GO_REST_END_POINT,usersPojo,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.statusCode(),201);
    }

    @Test
    public void createUserJson()
    {
        String user = "{\n" +
                "        \"name\": \"Uma Bose\",\n" +
                "        \"email\": \""+generateEmail()+"\",\n" +
                "        \"gender\": \"female\",\n" +
                "        \"status\": \"active\"\n" +
                "    }";
        Response response = restClient.post(GO_REST_BASE_URL,GO_REST_END_POINT,user,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.statusCode(),201);
    }

    @Test
    public void deserelizeUserTest()
    {
        UsersPojo usersPojo = new UsersPojo("Priyanka",generateEmail(),"female","active");
        Response createUserResponse = restClient.post(GO_REST_BASE_URL,GO_REST_END_POINT,usersPojo,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(createUserResponse.statusCode(),201);

        JsonPath js = createUserResponse.jsonPath();
        String userId = js.getString("id");

        Response response = restClient.get(GO_REST_BASE_URL,GO_REST_END_POINT+"/"+userId,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);

        UsersPojo usersPojo1 = JsonUtils.deserelize(response,UsersPojo.class);
    }
}
