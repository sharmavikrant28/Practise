package dev.practise.arrays;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    public static void main(String[] args) {
        int[] array = {0, 4, 3, 0};
        int target = 0;

        System.out.println("Indices that make the target sum are: " + Arrays.toString(findTwoSumIndices(array, target)));
    }

    private static int[] findTwoSumIndices(final int[] array, final int target) {

        var numToIndexMap = new HashMap<Integer, Integer>();

        for(int index = 0; index < array.length; index++) {
            int difference = target - array[index];
            if (numToIndexMap.containsKey(difference)) {
                return new int[]{index, numToIndexMap.get(difference)};
            }
            numToIndexMap.put(array[index], index);
        }
        return new int[]{-1,-1};
    }
}
