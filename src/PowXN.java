public class PowXN {
    public static double myPow(double x, int n) {
        if (n == 0) return 1; // Base case: x^0 = 1
        if (n < 0) { // If n is negative, convert to positive and take reciprocal
            x = 1 / x;
            n = -n;
        }
        double result = 1;
        while (n > 0) {
            if ((n & 1) == 1) { // If n is odd, multiply result by x
                result *= x;
            }
            x *= x; // Square x for the next iteration
            n >>= 1; // Divide n by 2
        }
        return result;
    }


    // Iterative approach
    // failing this scenario: myPow(2.00000, -2147483648) please check
    public static double myPow0(double x, int n) {
        long power = n; // Use long to handle edge case of Integer.MIN_VALUE
        if (power == 0) return 1; // Base case: x^0 = 1
        if (power < 0) { // If n is negative, convert to positive and take reciprocal
            x = 1 / x;
            power = -power;
        }
        double result = 1;
        double doublingX = x; // Use a variable to hold the value of x
        while (power != 0) {
            if (power % 2 == 1) { // If n is odd, multiply result by x
                result *= doublingX;
            }
            doublingX *= doublingX; // Square x for the next iteration
            power /= 2; // Divide n by 2
        }
        return result;
    }


    // Recursive approach
    public static double myPow1(double x, int n) {
        if (n < 0)
            return 1 / myPow1(x, Math.abs(n));
        if (n == 0)
            return 1;

        double res = myPow1(x, n / 2);

        if (n % 2 == 1)
            return x * res * res;

        return res * res;
    }

    public static void main(String[] args) {
        System.out.println(myPow0(2.00000, -2)); // Example usage
        System.out.println(myPow0(2.00000, 10)); // Example usage
        System.out.println(myPow0(2.00000, -2147483648)); // failing case
    }
}
