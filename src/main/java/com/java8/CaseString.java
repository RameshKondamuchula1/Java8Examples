package com.java8;

public class CaseString {

    public static void main(String[] args) {

    }

    static String convertToLower(String input) {
        StringBuilder sb = new StringBuilder();

        char[] chr = input.toCharArray();
        for(char c: chr) {
           int ch = (int) c;
            if (ch >=97 && ch <= 122 ) {
                ch = ch - 32;
               sb.append((char) c);
            } else {
                sb.append((char) c);
            }

        }

        return sb.toString();
    }
}
