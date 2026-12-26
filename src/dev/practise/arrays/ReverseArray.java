package dev.practise.arrays;

import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};

        /*System.out.println("Reversed array using a new array" +
                Arrays.toString(reverseArrayWithNewArray(arr)));*/
        System.out.println("Reversed array without using a new array" +
                Arrays.toString(reverseArrayWithoutNewArray(arr)));
    }

    /*private static int[] reverseArrayWithNewArray(final int[] array) {
        int arraySize = array.length;
        int[] reversedArray = new int[arraySize];
        for (int index = arraySize - 1, revArrIndex = 0;
             index >= 0; index--, revArrIndex++) {
            reversedArray[revArrIndex] = array[index];
        }
        return reversedArray;
    }*/

    private static int[] reverseArrayWithoutNewArray(final int[] array) {
        if (null == array) {
            throw new IllegalArgumentException();
        }
        int arraySize = array.length;
        int temp = 0;
        for (int beginInd = 0, endInd = arraySize - 1; beginInd < endInd; beginInd++, endInd--) {
            temp = array[beginInd];
            array[beginInd] = array[endInd];
            array[endInd] = temp;
        }
        return array;
    }
}
