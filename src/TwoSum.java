import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    private static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[0]; // Return empty array if input is invalid
        }

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j}; // Return indices of the two numbers
                }
            }
        }

        return new int[0]; // Return empty array if no solution found
    }

    private static int[] twoSumOptimized(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[0];
        }

        Map<Integer, Integer> numMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numMap.containsKey(complement)) {
                return new int[]{numMap.get(complement), i};
            }
            numMap.put(nums[i], i);
        }

        return new int[0];
    }

    // Variation of Two Sum problem: Check if there are two numbers that add up to the target
    // without returning their indices.
    // This can be useful in scenarios where we just need to verify the existence of such a pair.
    // input may contain multiple pairs, but we only need to check if at least one exists.
    private static boolean twoSumOptimizedVariation(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return false;
        }

        Map<Integer, Integer> numMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (numMap.containsKey(complement)) {
                return true;
            }
            numMap.put(nums[i], i);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        // Using brute force approach
        int[] result = twoSum(nums, target);
        System.out.println("Brute Force Result: Indices " + result[0] + " and " + result[1]);
        // Using optimized approach
        int[] optimizedResult = twoSumOptimized(nums, target);
        System.out.println("Optimized Result: Indices " + optimizedResult[0] + " and " + optimizedResult[1]);

        int [] nums1 = {3,2,4};
        int target1 = 6;
        // Using brute force approach
        int[] result1 = twoSum(nums1, target1);
        System.out.println("Brute Force Result: Indices " + result1[0] + " and " + result1[1]);
        // Using optimized approach
        int[] optimizedResult1 = twoSumOptimized(nums1, target1);
        System.out.println("Optimized Result: Indices " + optimizedResult1[0] + " and " + optimizedResult1[1]);

        int [] nums2 = {3,3};
        int target2 = 6;
        // Using brute force approach
        int[] result2 = twoSum(nums2, target2);
        System.out.println("Brute Force Result: Indices " + result2[0] + " and " + result2[1]);
        // Using optimized approach
        int[] optimizedResult2 = twoSumOptimized(nums2, target2);
        System.out.println("Optimized Result: Indices " + optimizedResult2[0] + " and " + optimizedResult2[1]);

    }
}
