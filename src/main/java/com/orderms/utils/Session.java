package com.orderms.utils;

public class Session {

    private static String username;

    public static void login(
            String user
    ){
        username=user;
    }

    public static void logout(){
        username=null;
    }

    public static String getUser(){
        return username;
    }

}