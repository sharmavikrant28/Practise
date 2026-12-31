package dev.practise.dsa;

import java.util.*;

public class IntersectionOfArrays {

    public static void main(String[] args) {
        int[] arr1 = {2, 2, 2, 4, 5, 6, 4, 7, 4, 6};
        int[] arr2 = {2, 4, 6};

        System.out.println("Intersection of provided arrays is: " + Arrays.toString(findIntersectionOfArrays(arr1, arr2)));
    }

    private static Integer[] findIntersectionOfArrays(final int[] arr1, final int[] arr2) {
        Set<Integer> intersection = new HashSet<>();
        Set<Integer> arr1Set = new HashSet<>();
        for (int no: arr1) {
            arr1Set.add(no);
        }
        for (int noInArr2: arr2) {
            if (arr1Set.contains(noInArr2)) {
                intersection.add(noInArr2);
            }
        }
        return intersection.toArray(new Integer[0]);
    }
}
