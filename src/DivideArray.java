import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DivideArray {

    /*
    * You are given an integer array nums consisting of 2 * n integers.

        You need to divide nums into n pairs such that:

        Each element belongs to exactly one pair.
        The elements present in a pair are equal.
        Return true if nums can be divided into n pairs, otherwise return false.



        Example 1:

        Input: nums = [3,2,3,2,2,2]
        Output: true
        Explanation:
        There are 6 elements in nums, so they should be divided into 6 / 2 = 3 pairs.
        If nums is divided into the pairs (2, 2), (3, 3), and (2, 2), it will satisfy all the conditions.
        Example 2:

        Input: nums = [1,2,3,4]
        Output: false
        Explanation:
        There is no way to divide nums into 4 / 2 = 2 pairs such that the pairs satisfy every condition.
    * */
    public static boolean divideArray(int[] nums) {
        if (nums.length % 2 != 0) return false;
        // Create a frequency map to count occurrences of each number
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Check if all numbers have even occurrences
        for (int count : frequencyMap.values()) {
            if (count % 2 != 0) {
                return false; // If any number has an odd count, return false
            }
        }
        System.gc();

        return true; // All numbers have even counts, return true
    }

    // [1,2,3,4] -> [1,2], [3,4]
    // [4,5,3,2,1] -> (4,5), (3,2), (1)
    // split an array into sub-arrays of size k, grouping elements into pairs (or any k size),
    // and if the array length isn't divisible by k, the last group should contain the remaining elements.
    public static List<int[]> splitArrayIntoSubArray(int[] nums, int k) {
        ArrayList<int[]> subArrays = new ArrayList<>();
        for (int i = 0; i < nums.length; i += k) {
            int end = Math.min(i + k, nums.length); // Ensure we don't go out of bounds
            int[] subArray = new int[end - i];
            System.arraycopy(nums, i, subArray, 0, end - i);
            subArrays.add(subArray);
        }
        return subArrays;
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 3, 2, 2, 2};
        System.out.println(divideArray(nums1)); // Output: true

        int[] nums2 = {1, 2, 3, 4};
        System.out.println(divideArray(nums2)); // Output: false

        int[] nums3 = {4, 5, 3, 2, 1};
        List<int[]> subarray = splitArrayIntoSubArray(nums3, 2); // Example of splitting into pairs
        subarray.forEach(arr -> System.out.println(Arrays.toString(arr)));

        int[] nums4 = {1, 2, 3, 4, 5};
        List<int[]> subarray2 = splitArrayIntoSubArray(nums4, 3); // Example of splitting into groups of 3
        subarray2.forEach(arr -> System.out.println(Arrays.toString(arr)));

        System.out.println("Splitting into same pair sub-arrays:");
        int[] nums5 = {1, 2, 1, 3, 2, 3};
        List<int[]> sortedSubArray = splitArrayIntoSortedSubArray(nums5, 2); // Example of splitting into pairs
        sortedSubArray.forEach(arr -> System.out.println(Arrays.toString(arr)));

        System.out.println("Splitting into paired sub-arrays:");
        int[] nums6 = {1, 2, 3, 4, 5, 6};
        List<int[]> pairedSubArray = splitArrayIntoSubArray(nums6, 2); // Example of splitting into pairs
        pairedSubArray.forEach(arr -> System.out.println(Arrays.toString(arr)));

        System.out.println("Splitting into same element pairs:");
        int[] nums7 = {3, 2, 3, 2, 2, 2};
        List<int[]> sameElementPairs = splitIntoSameElementPairs(nums7);
        sameElementPairs.forEach(arr -> System.out.println(Arrays.toString(arr)));

        int[] nums8 = {1, 2, 2, 2, 3, 3};
        List<int[]> sameElementPairs2 = splitIntoSameElementPairs(nums8);
        sameElementPairs2.forEach(arr -> System.out.println(Arrays.toString(arr)));
    }

    private static List<int[]> splitArrayIntoSortedSubArray(int[] nums, int k) {
        Arrays.sort(nums);
        ArrayList<int[]> subArrays = new ArrayList<>();
        for (int i = 0; i < nums.length; i += k) {
            int currentGroupSize = Math.min(k, nums.length - i);
            int[] group = new int[currentGroupSize];
            for (int j = 0; j < currentGroupSize; j++) {
                group[j] = nums[i + j];
            }
            subArrays.add(group);
        }
        return subArrays;
    }

    // nums = [3,2,3,2,2,2]
    // split into pairs of same elements, e.g., [2,2], [3,3], [2,2]
    // This method sorts the array first and then splits it into sub-arrays of size k.
    public static List<int[]> splitIntoSameElementPairs(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        List<int[]> result = new ArrayList<>();

        // Count frequencies
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Build pairs from frequency map
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int val = entry.getKey();
            int count = entry.getValue();

            // Add floor(count / 2) pairs of [val, val]
            for (int i = 0; i < count / 2; i++) {
                result.add(new int[]{val, val});
            }
        }

        return result;
    }
}