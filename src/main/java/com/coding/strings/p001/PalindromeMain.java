package com.coding.strings.p001;

public class PalindromeMain {
    
    public static void main(String[] args) {
        String name = "madam";
        boolean isPalindrome = Palindrome.palindrome(name);
        System.out.println(name + ": " + (isPalindrome ? "is palindrome" : "is NOT palindrome"));
    }
    
}
