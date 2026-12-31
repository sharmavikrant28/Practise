package dev.practise.dsa;

import java.util.Arrays;

public class RotateByKPositions_ExtraSpace {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        System.out.println("Rotated array: " + Arrays.toString(rotateByKPositions(arr, k)));
    }

    private static int[] rotateByKPositions(final int[] arr, int k) {
        int arrLength = arr.length;
        k = k%arrLength;
        int[] buffer = new int[k];
        for (int end = arrLength - 1, ind = k - 1; end >= arrLength - k; end--, ind--) {
            buffer[ind] = arr[end];
        }
        for (int end = arrLength - k - 1; end >= 0; end--) {
            arr[end + k] = arr[end];
        }
        for (int bi = 0, mi = 0; bi < k; bi++, mi++) {
            arr[mi] = buffer[bi];
        }
        return arr;
    }
}
