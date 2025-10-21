package com.onemount.java_validation;

import java.util.Locale;
import java.util.ResourceBundle;

public class ErrorUtils {
    public static String resolveMessage(String code) {
        ResourceBundle bundle = ResourceBundle.getBundle("errors", Locale.getDefault());
        return bundle.containsKey(code) ? bundle.getString(code) : code;
    }
}
