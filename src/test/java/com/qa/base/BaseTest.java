package com.qa.base;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.client.RestClient;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

@Listeners(ChainTestListener.class)
public class BaseTest {

    public static RestClient restClient;

    public final String GO_REST_BASE_URL = "https://gorest.co.in";
    public final String CONTACTS_BASE_URL="https://thinking-tester-contact-list.herokuapp.com/";
    public final String BASIC_AUTH_URL = "https://the-internet.herokuapp.com";
    public final String FAKE_STORE_BASE_URL = "https://fakestoreapi.com";
    public final String AMEDUS_BASE_URL="";


    public final String GO_REST_END_POINT = "/public/v2/users";
    public final String CONTACTS_END_POINT = "/users/login";
    public final String BASIC_AUTH_END_POINT = "/basic_auth";
    public final String CONTACT_ENDPOINT = "/contacts";
    public final String FAKE_STORE_PRODUCTS = "/products";
    public final String AMEDUS_END_POINT="";

    @BeforeSuite
    public void setupAllure()
    {
        RestAssured.filters(new AllureRestAssured());
    }

    @BeforeTest
    public void setup()
    {
        restClient = new RestClient();
    }


}
