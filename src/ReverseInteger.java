public class ReverseInteger {
    public int reverse(int x) {
        int reversed = 0;
        while (x != 0) {
            int digit = x % 10;
            // Check for overflow/underflow
            if (reversed > Integer.MAX_VALUE / 10 || (reversed == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (reversed < Integer.MIN_VALUE / 10 || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) return 0;

            reversed = reversed * 10 + digit;
            x /= 10;
        }
        return reversed;
    }

    public int reverse1(int x) {
        int rev = 0;
        while (x != 0) {
            rev = rev * 10 + x % 10;
            x /= 10;
        }
        return (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) ? 0 : rev;

    }

    // Given an integer x, return true if x is a palindrome, and false otherwise.
    public boolean isPalindrome(int x) {
        if (x < 0) return false; // Negative numbers are not palindromes
        int original = x, reversed = 0;
        while (x != 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return original == reversed;
    }



    public static void main(String[] args) {
        ReverseInteger reverseInteger = new ReverseInteger();
        int number = 123; // Example number to reverse
        int reversedNumber = reverseInteger.reverse1(number);
        System.out.println("Original Number: " + number);
        System.out.println("Reversed Number: " + reversedNumber);

        int negativeNumber = -123; // Example negative number to reverse
        int reversedNegativeNumber = reverseInteger.reverse1(negativeNumber);
        System.out.println("Original Negative Number: " + negativeNumber);
        System.out.println("Reversed Negative Number: " + reversedNegativeNumber);
    }
}
