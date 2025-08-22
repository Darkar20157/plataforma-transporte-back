package com.bussiness.rey.leon.plattaform.utils;

public class Strings {

    public static Boolean isNotBlank(String value) {
        if (value.equals("")) {
            return true;
        }else {
            return false;
        }
    }

    public static Boolean isNull(String value ) {
        if (value == null) {
            return true;
        }else {
            return false;
        }
    }
}
