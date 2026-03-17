package com.coding.strings.p001;

public class Palindrome {
    
    public static boolean palindrome(String str) {
        StringBuilder strBuilder = new StringBuilder();
        for (int i = str.length()-1; i >= 0; i--) {
            strBuilder.append(str.charAt(i));
        }
        return strBuilder.toString().equals(str);
    }
    
}
