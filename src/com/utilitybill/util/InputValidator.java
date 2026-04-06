package com.utilitybill.util;

public final class InputValidator {
    private InputValidator(){
        //prevent instantiation
    }
    public static boolean isValidReading(int previous , int current){
        return previous >=0 && current >=0 && current>=0 && current >=previous;
    }
    public static boolean isValidName(String name){
        return name != null && !name.trim().isEmpty();
    }
}
