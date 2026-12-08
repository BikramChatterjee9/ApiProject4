package com.qa.utility;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

import java.io.IOException;

public class JsonUtils {

    public static ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T deserelize(Response response, Class<T> targetClass)
    {
        try {
            return objectMapper.readValue(response.getBody().asString(),targetClass);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
