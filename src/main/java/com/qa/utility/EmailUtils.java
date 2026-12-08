package com.qa.utility;

public class EmailUtils {

    public static String generateEmail()
    {
        String email = "naveen"+System.currentTimeMillis()+"@open.com";
        return email;
    }
}
