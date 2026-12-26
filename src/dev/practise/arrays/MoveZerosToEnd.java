package dev.practise.arrays;

import java.util.Arrays;

public class MoveZerosToEnd {

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};

        System.out.println("Final array after moving zeros to the end: " + Arrays.toString(moveZerosToEnd(arr)));
    }

    private static int[] moveZerosToEnd(final int[] array) {

        for(int index = 0, zeroInd = -1; index < array.length; index++) {
            if(zeroInd == -1 && 0 == array[index]) {
                zeroInd = index;
            } else if (zeroInd != -1) {

            }
        }
        return array;
    }
}
