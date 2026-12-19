package StringProblems;

public class ValidPalindrome {
    public boolean validPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) == s.charAt(r)) {
                l++;
                r--;
                continue;
            }
            return isPalindrome(s, l + 1, r) || isPalindrome(s, l, r - 1);
        }
        return true;
    }

    public boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) == s.charAt(r)) {
                l++;
                r--;
                continue;
            }
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome validPalindrome = new ValidPalindrome();
        String s1 = "abca"; // Example string
        System.out.println("Is valid palindrome (with one deletion): " + validPalindrome.validPalindrome(s1)); // Output: true

        String s2 = "racecar"; // Example string
        System.out.println("Is valid palindrome (with one deletion): " + validPalindrome.validPalindrome(s2)); // Output: true

        String s3 = "abc"; // Example string
        System.out.println("Is valid palindrome (with one deletion): " + validPalindrome.validPalindrome(s3)); // Output: false

        String s4 = "tacocats";
        System.out.println("Is valid palindrome (with one deletion): " + validPalindrome.validPalindrome(s4)); // Output: true
    }
}
