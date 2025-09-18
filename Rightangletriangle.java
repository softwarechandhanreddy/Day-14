package com.codegnan.patternexamples;

public class Rightangletriangle {
    public static void main(String[] args) {
        int n = 5; // height of the triangle

        for (int i = 1; i <= n; i++) {
            // print stars for each row
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println(); // move to next line
        }
    }
}
