package com.qa.contacts;

import com.qa.base.BaseTest;
import com.qa.constants.AuthType;
import com.qa.manager.ConfigManager;
import com.qa.pojo.ContactsPojo;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CreateContactTest extends BaseTest {

    public String tokenId;

    @BeforeMethod
    public void setup()
    {
        ContactsPojo contactsPojo = new ContactsPojo("rapanomik@gmail.com","vicky123");
        Response response = restClient.post(CONTACTS_BASE_URL,CONTACTS_END_POINT,contactsPojo,null,null, AuthType.NOAUTH, ContentType.JSON);
        JsonPath js = response.jsonPath();
        tokenId = js.getString("token");
        System.out.println("token is "+tokenId);
        ConfigManager.set("bearerToken",tokenId);
    }

    @Test
    public void getContacts()
    {
//        restClient.get(CONTACTS_BASE_URL,CONTACT_ENDPOINT,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);

//        restClient.get(GO_REST_BASE_URL,GO_REST_END_POINT,null,null, AuthType.BEARER_TOKEN, ContentType.JSON);
    }
}
