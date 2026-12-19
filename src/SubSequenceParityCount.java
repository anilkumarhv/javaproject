public class SubSequenceParityCount {

    // what is the time and space complexity of this code?
    // Time Complexity: O(n), where n is the length of the input array nums.
    // Space Complexity: O(n), due to the use of a 2D array dp to store the counts of even and odd subsequences.
    public static int maximumLength(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][2];
        dp[0][nums[0] % 2] = 1; // Initialize the first element's parity count

        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][0]; // Carry forward the even count
            dp[i][1] = dp[i - 1][1]; // Carry forward the odd count

            if (nums[i] % 2 == 0) {
                dp[i][0]++; // Increment even count
            } else {
                dp[i][1]++; // Increment odd count
            }
        }

        return Math.max(dp[n - 1][0], dp[n - 1][1]); // Return the maximum of even or odd counts
    }


    public static int maxLength(int[] nums) {
        if (nums == null || nums.length < 2) return nums.length;

        int oddCount = 0, evenCount = 0;
        for (int num : nums) {
            if (num % 2 == 0) evenCount++;
            else oddCount++;
        }

        // Max subsequence with even pair sums
        int maxEvenSum = Math.max(oddCount, evenCount);

        // Max subsequence with odd pair sums (i.e., alternating parity)
        int altLen = 1;
        int lastParity = nums[0] % 2;

        for (int i = 1; i < nums.length; i++) {
            int currentParity = nums[i] % 2;
            if (currentParity != lastParity) {
                altLen++;
                lastParity = currentParity;
            }
        }

        return Math.max(maxEvenSum, altLen);
    }

    // best approach

    public static int bestApproach(int[] nums) {
        int[] evenOdd = new int[2], altCount = new int[2];
        for (int num : nums) {
            evenOdd[num % 2]++;
            altCount[num % 2] = altCount[1 - num % 2] + 1; // Count alternating subsequence
        }
        return Math.max(
                Math.max(evenOdd[0], evenOdd[1]), // Max of even or odd subsequences
                Math.max(altCount[0], altCount[1]) // Max of alternating subsequences
        );
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4};
        System.out.println(bestApproach(nums1)); // Output: 4

        int[] nums2 = {1, 2, 1, 1, 2, 1, 2};
        System.out.println(bestApproach(nums2)); // Output: 6

        int[] nums3 = {1, 3};
        System.out.println(bestApproach(nums3)); // Output: 2

    }
}
