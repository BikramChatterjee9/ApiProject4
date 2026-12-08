package com.qa.fakestore;

import com.qa.base.BaseTest;
import com.qa.constants.AuthType;
import com.qa.pojo.ProductsPojo;
import com.qa.utility.JsonUtils;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void m1()
    {
        Response response = restClient.get(FAKE_STORE_BASE_URL,FAKE_STORE_PRODUCTS,null,null, AuthType.NOAUTH, ContentType.ANY);
        Assert.assertEquals(response.statusCode(),200);

        ProductsPojo[] products = JsonUtils.deserelize(response, ProductsPojo[].class);

        for(ProductsPojo p : products)
        {
            System.out.println(p.getId());
            System.out.println(p.getTitle());
            System.out.println(p.getPrice());
            System.out.println(p.getDescription());
            System.out.println(p.getCategory());
            System.out.println(p.getImage());

            System.out.println(p.getRating().getCount());
            System.out.println(p.getRating().getRate());


        }

    }
}
