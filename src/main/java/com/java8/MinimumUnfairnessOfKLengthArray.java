package com.java8;

import java.util.Arrays;

public class MinimumUnfairnessOfKLengthArray {

    public static void main(String[] args) {
        System.out.println("Min Unfairness Arrays" + Arrays.toString(minUnfairnes(new int[]{2, 4, 7, 1, 6, 8, 9, 3}, 3)));
    }

    private static int[] minUnfairnes(int[] ints, int k) {
        int[] res = new int[k];
        int currentMin = 0;
        int startIndex = 0;

        Arrays.sort(ints);

        for(int i = 0; i < ints.length - k; i++) {

        }

        return res;
    }
}
