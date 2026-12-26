package dev.practise.arrays;

public class FindMissingNumber {

    public static void main(String[] args) {
        int[] array = {};

        System.out.println("Missing number in given array is: " + findMissingNumber(array));
    }

    private static int findMissingNumber(final int[] array) {
        int sumOfAll = 0;
        int arrayLength = array.length;
        int expectedLength = arrayLength + 1;
        for(int index = 0; index < arrayLength; index++) {
            sumOfAll += array[index];
        }
        return expectedLength*(expectedLength + 1)/2 - sumOfAll;
    }
}
