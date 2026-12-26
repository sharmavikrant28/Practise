package dev.practise.arrays;

public class BinarySearchSortedArray {

    public static void main(String[] args) {
        int[] sortedArr = {2, 5, 7, 12, 19, 55, 67, 98, 345, 567, 678, 1234};
        int target = 19;

        System.out.println("Index position of target '" + target + "' is: " + findPositionIndexOfTargetNumber(sortedArr, target));
    }

    private static int findPositionIndexOfTargetNumber(final int[] sortedArray, final int target) {
        int positionIndex = -1;
        int left = 0, right = sortedArray.length - 1;
        while (left <= right) {
            int mid = left + (right - left)/2;
            if (sortedArray[mid] == target) {
                return mid;
            } else if (sortedArray[mid] < target) {
                left = mid + 1;
            } else if (sortedArray[mid] > target) {
                right = mid -1;
            }
        }
        return positionIndex;
    }
}
