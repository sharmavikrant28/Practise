package dev.practise.arrays;

import java.util.Arrays;

public class MergeTwoSortedArrays {

    public static void main(String[] args) {
        int[] arr1 = {-5,-1,3};
        int[] arr2 = {-4,0,9};

        System.out.println("Merged sorted array: " + Arrays.toString(mergeSortArrays(arr1, arr2)));
    }

    private static int[] mergeSortArrays(final int[] array1, final int[] array2) {
        int array1Length = array1.length;
        int array2Length = array2.length;
        int[] mergedSortedArray = new int[array1Length + array2Length];
        int array1Index = 0;
        int array2Index = 0;
        int lastIndexFilled = -1;
        while(array1Index < array1Length || array2Index < array2Length) {
            if (array1Index < array1Length && array2Index < array2Length) {
                if (array1[array1Index] < array2[array2Index]) {
                    lastIndexFilled++;
                    mergedSortedArray[lastIndexFilled] = array1[array1Index++];
                } else if(array1[array1Index] > array2[array2Index]) {
                    lastIndexFilled++;
                    mergedSortedArray[lastIndexFilled] = array2[array2Index++];
                } else {
                    lastIndexFilled++;
                    mergedSortedArray[lastIndexFilled] = array1[array1Index++];
                    lastIndexFilled++;
                    mergedSortedArray[lastIndexFilled] = array2[array2Index++];
                }
            } else {
                if (array1Index < array1Length) {
                    lastIndexFilled++;
                    mergedSortedArray[lastIndexFilled] = array1[array1Index++];
                } else if (array2Index < array2Length) {
                    lastIndexFilled++;
                    mergedSortedArray[lastIndexFilled] = array2[array2Index++];
                }
            }
        }
        return mergedSortedArray;
    }
}
