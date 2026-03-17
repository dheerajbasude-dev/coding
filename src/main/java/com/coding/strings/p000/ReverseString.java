package com.coding.strings.p000;

public class ReverseString {
    
    public static String reverseString(String str) {
        StringBuilder strBuilder = new StringBuilder();
        for (int i = str.length()-1; i >= 0; i--) {
            strBuilder.append(str.charAt(i));
        }
        return strBuilder.toString();
    }
}
