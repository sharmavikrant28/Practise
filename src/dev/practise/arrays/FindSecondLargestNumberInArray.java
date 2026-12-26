package dev.practise.arrays;

import java.util.Arrays;

public class FindSecondLargestNumberInArray {

    public static void main(String[] args) {
        int[] arr = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        //{10,50,50,20};
        //{-10,-20,-5};
        //{10, 40, 20, 50, 30, 50}
        //{5,5,5};

        System.out.println("Second largest number in array" +
                Arrays.toString(arr) + " is " + findSecondLargestNumberInArray(arr));
    }

    private static int findSecondLargestNumberInArray(final int[] array) {
        int largestNo = array[0];
        int secondLargestNo = array[1];

        for(int index = 1; index < array.length; index++) {
            if (array[index] > largestNo) {
                secondLargestNo = largestNo;
                largestNo = array[index];
            } else if (array[index] != largestNo &&
                    array[index] > secondLargestNo) {
                secondLargestNo = array[index];
            }
        }

        if (largestNo == secondLargestNo) {
            throw new IllegalArgumentException("No unique second largest number was found");
        }
        return secondLargestNo;
    }
}
