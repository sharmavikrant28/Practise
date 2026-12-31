package dev.practise.dsa;

import java.util.Arrays;

public class RotateByKPositions_NoExtraSpace {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        System.out.println("Rotated array: " + Arrays.toString(rotateByKPositions(arr, k)));
    }

    private static int[] rotateByKPositions(final int[] arr, int k) {
        int arrLength = arr.length;
        reverseFromToInArray(arr, 0, arrLength - 1);
        reverseFromToInArray(arr, 0, k - 1);
        reverseFromToInArray(arr, arrLength - k - 1, arrLength - 1);
        
        return arr;
    }

    private static void reverseFromToInArray(final int[] array, final int initPos, final int endPos) {
        for (int begin = initPos, end = endPos; begin <= end; begin++, end--) {
            int temp = array[begin];
            array[begin] = array[end];
            array[end] = temp;
        }
    }
}
