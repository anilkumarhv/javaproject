package ArraysProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class FindKthLargestElement {

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // Remove the smallest element if size exceeds k
            }
        }
        return minHeap.peek(); // The root of the min-heap is the kth largest element
    }

    public static int findKthLargest2(int[] nums, int k) {
        int[] counts = new int[20_001];
        for (int num : nums) {
            counts[num + 10_000]++;
        }
        int j = counts.length - 1;
        while (k > 0) {
            k -= counts[j--];
        }
        return j - 10_000 + 1;
    }


    public static int findKthLargestUsingMap(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Step 1: Count frequency of each number
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Sort keys in descending order
        List<Integer> sortedKeys = new ArrayList<>(freqMap.keySet());
        sortedKeys.sort(Collections.reverseOrder()); // descending

        // Step 3: Find the kth largest
        for (int num : sortedKeys) {
            k -= freqMap.get(num);
            if (k <= 0) {
                return num;
            }
        }

        return -1; // Should not happen

    }

    // Variation of the problem: Find the kth largest element in a sorted array
    public static int findKthLargestInSortedArray(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k]; // Since the array is sorted, the kth largest is at this index
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        int[] nums2 = {1, 2, 2, 3, 3, 4, 5, 5, 6};
        int k = 4;
        int kthLargest = findKthLargest(nums, k);
        System.out.println("The " + k + "th largest element is: " + kthLargest);

        int kthLargestUsingSort = findKthLargest2(nums2, k);
        System.out.println("The " + k + "th largest element using sort is: " + kthLargestUsingSort);

        int kthLargestUsingMap = findKthLargestUsingMap(nums, k);
        System.out.println("The " + k + "th largest element using map is: " + kthLargestUsingMap);

    }
}
