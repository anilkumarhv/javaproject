import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindFistAndLstPositionInSortedArrayUsingHashMap {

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


    private static int[] searchRange(int[] nums, int target) {
        if (nums.length == 0 || nums[0] > target || nums[nums.length - 1] < target) {
            return new int[]{-1, -1};
        }

        List<Integer> indices = IntStream.range(0, nums.length)
                .filter(i -> nums[i] == target)
                .boxed()
                .collect(Collectors.toList());
        if (indices.isEmpty()) {
            return new int[]{-1, -1}; // Target not found
        }
        return new int[]{indices.get(0), indices.get(indices.size() - 1)}; // Return first and last position

    }

    private static int countUniqueElements(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        return Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toSet())
                .size();
    }

    private static int countOccurrences(int[] nums, int target) {
        if (nums.length == 0 || nums[0] > target || nums[nums.length - 1] < target) {
            return 0; // Target not present in the array
        }

        Map<Integer, Long> countMap = Arrays.stream(nums).filter(num -> num == target)
                .boxed()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()));
        int count = countMap.getOrDefault(target, 0L).intValue();

        System.out.println("Count of occurrences of " + target + ": " + count);

        return (int) Arrays.stream(nums).filter(num -> num == target).count();
    }
}
