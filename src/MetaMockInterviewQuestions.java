public class MetaMockInterviewQuestions {

    /*
     *    Q1 : given an array of integers and target integers, determine if it has a subarray of integers that add up to exactly the target.
     *    *  Example: with a target of 9 and an array of [4, 2, 5, 2, 6, 1], we return true.
     * */
    private static boolean isValidSubArray(int[] nums, int target) {
        int l = 0;
        int sum = 0;

        for (int r = 0; r < nums.length; r++) {
            sum += nums[r]; // Add the current element to the sum

            // If the sum exceeds the target, move the left pointer to reduce the sum
//            while (sum > target && l <= r) {
            while (sum > target) {
                sum -= nums[l];
                l++;
            }

            // Check if we have found a valid subarray
            if (sum == target) {
                return true; // Found a valid subarray
            }
        }
        return false; // No valid subarray found
    }

    /*
    *  Q2 : given a string, return true it forms a valid palindrome. additionally, uppercase letter can be treated as a lowercase letters,
    *  and only alphanumeric characters can contribute to a palindrome.
    *  questions:
    *  empty string : no
    *  digits and letters : yes
    *  whitespace : yes
    *  example: "race$car" -> true
    * */
    private static boolean isValidPalindrome(String s) {
        if (s == null || s.isEmpty()) return false; // Empty string is not a valid palindrome

        int left = 0, right = s.length() - 1;

        while (left < right) {
            // Move left pointer to the next alphanumeric character
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Move right pointer to the previous alphanumeric character
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare characters in a case-insensitive manner
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false; // Not a valid palindrome
            }
            left++;
            right--;
        }

        return true; // Valid palindrome
    }

    public static void main(String[] args) {
        int[] nums1 = {4, 2, 5, 2, 6, 1};
        int target1 = 9;
        System.out.println("Is valid subarray: " + isValidSubArray(nums1, target1)); // true

        int[] nums2 = {1, 2, 3, 4};
        int target2 = 10;
        System.out.println("Is valid subarray: " + isValidSubArray(nums2, target2)); // false

        int[] nums3 = {5, 5, 5, 5};
        int target3 = 15;
        System.out.println("Is valid subarray: " + isValidSubArray(nums3, target3)); // true


        String str1 = "race$car";
        System.out.println("Is valid palindrome: " + isValidPalindrome(str1)); // true

        String str2 = "R__101@r";
        System.out.println("Is valid palindrome: " + isValidPalindrome(str2)); // true
    }


}
