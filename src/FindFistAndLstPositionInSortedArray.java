/**
 * Binary Search Algorithm
 * This code implements a binary search algorithm to find the first and last positions of a target value in a sorted array.
 * It also includes methods to count occurrences of the target and count unique elements in the array.
 * * The searchRange method finds the first and last positions of the target value.
 * * * The countOccurrences method counts how many times the target value appears in the array.
 */

// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
// 34. Find First and Last Position of Element in Sorted Array
// Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.
//If target is not found in the array, return [-1, -1].
//You must write an algorithm with O(log n) runtime complexity.
public class FindFistAndLstPositionInSortedArray {

    public static int[] searchRange(int[] nums, int target) {
        int[] result = {-1, -1};
        if (nums.length == 0 || (target < nums[0] || target > nums[nums.length - 1])) {
            return result;
        }
        // use binary search to find the first and last position of target
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] >= target)
                right = mid - 1;
            else
                left = mid + 1;
        }

        if (nums[left] != target) {
            return result;
        }

        result[0] = left; // first position

        left = 0;
        right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] <= target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        result[1] = right; // last position
        return result;
    }

    // variant question 1: find the count of occurrences of target in the array

    public static int countOccurrences(int[] nums, int target) {
        if (nums.length == 0 || (target < nums[0] || target > nums[nums.length - 1])) {
            return 0;
        }
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] >= target)
                right = mid - 1;
            else
                left = mid + 1;
        }
        if (nums[left] != target)
            return 0; // target not found
        int firstPosition = left;
        left = 0;
        right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] <= target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return (right - firstPosition) + 1; // count of occurrences

    }

    // variant question 2: find the count of unique elements
    public static int countUniqueElements(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int uniqueCount = 0;
        int i = 0;
        while (i < nums.length) {
            int target = nums[i];
            int left = i;
            int right = nums.length - 1;

            while (left <= right) {
                int mid = (left + right) / 2;
                if (nums[mid] <= target)
                    left = mid + 1;
                else
                    right = mid - 1;
            }
            // Count unique elements
            uniqueCount++;
            i = right + 1;
        }
        return uniqueCount;
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] result = searchRange(nums, target);
        System.out.println("First and Last Position: [" + result[0] + ", " + result[1] + "]");

        // Example with target not found
        int[] nums2 = {5, 7, 7, 8, 8, 10};
        int target2 = 6;
        int[] result2 = searchRange(nums2, target2);
        System.out.println("First and Last Position: [" + result2[0] + ", " + result2[1] + "]");

        // Example with empty array
        int[] nums3 = {};
        int target3 = 1;
        int[] result3 = searchRange(nums3, target3);
        System.out.println("First and Last Position: [" + result3[0] + ", " + result3[1] + "]");

        // similar variant question 1
        System.out.println("\nvariant question 1:\n find the count of occurrences of target in the array \n\t 1. if target is not present in the array, return 0 \n\t 2. you must write an algorithm with O(log n) runtime complexity");
        int[] nums4 = {5, 7, 7, 8, 8, 10};
        int target4 = 8;
        int count = countOccurrences(nums4, target4);
        System.out.println("Count of occurrences of " + target4 + ": " + count);

        // Example with target not found
        int[] nums5 = {5, 7, 7, 8, 8, 10};
        int target5 = 6;
        int count2 = countOccurrences(nums5, target5);
        System.out.println("Count of occurrences of " + target5 + ": " + count2);

        // Example with empty array
        int[] nums6 = {};
        int target6 = 1;
        int count3 = countOccurrences(nums6, target6);
        System.out.println("Count of occurrences of " + target6 + ": " + count3);

        // similar variant question 2
        System.out.println("\nvariant question 2:\n find the count of unique elements \n\t 1. if target is not present in the array, return 0 \n\t 2. you must write an algorithm with O(k log n) runtime complexity where k is the number of unique elements");
        int[] nums7 = {5, 7, 7, 8, 8, 10};
        int uniqueCount = countUniqueElements(nums7);
        System.out.println("Count of unique elements: " + uniqueCount);

        // Example with empty array
        int[] nums8 = {};
        int uniqueCount2 = countUniqueElements(nums8);
        System.out.println("Count of unique elements in empty array: " + uniqueCount2);

        // Example with all unique elements
        int[] nums9 = {1, 2, 3, 4, 5};
        int uniqueCount3 = countUniqueElements(nums9);
        System.out.println("Count of unique elements in all unique array: " + uniqueCount3);

    }
}
