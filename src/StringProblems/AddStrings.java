package StringProblems;

import java.util.StringTokenizer;

public class AddStrings {
    public static String addStrings(String num1, String num2) {

        StringBuilder result = new StringBuilder();
        int carry = 0;
        int n1 = num1.length() - 1;
        int n2 = num2.length() - 1;

        while (n1 >= 0 || n2 >= 0 || carry > 0) {
            int digit1 = (n1 >= 0) ? num1.charAt(n1--) - '0' : 0;
            int digit2 = (n2 >= 0) ? num2.charAt(n2--) - '0' : 0;

            int sum = digit1 + digit2 + carry;
            carry = sum / 10;
            result.append(sum % 10);
        }
        return result.reverse().toString();
    }

    public static String addStringsUsingStringTokenizer(String num1, String num2) {
        StringTokenizer tokenizer1 = new StringTokenizer(num1, "");
        StringTokenizer tokenizer2 = new StringTokenizer(num2, "");

        StringBuilder result = new StringBuilder();
        int carry = 0;

        while (tokenizer1.hasMoreTokens() || tokenizer2.hasMoreTokens() || carry > 0) {
            int digit1 = tokenizer1.hasMoreTokens() ? Integer.parseInt(tokenizer1.nextToken()) : 0;
            int digit2 = tokenizer2.hasMoreTokens() ? Integer.parseInt(tokenizer2.nextToken()) : 0;

            int sum = digit1 + digit2 + carry;
            carry = sum / 10;
            result.append(sum % 10);
        }
        return result.reverse().toString();
    }

    /*
     *  add two decimal strings
     *  This method takes two strings representing non-negative integers
     *  and returns their sum as a string.
     *  ex "123.456" + "456.34" = "579.796"
     * */
    public static String addDecimalStrings(String num1, String num2) {
        String[] parts1 = num1.split("\\.");
        String[] parts2 = num2.split("\\.");

        String integerPart1 = parts1[0];
        String integerPart2 = parts2[0];
        String decimalPart1 = parts1.length > 1 ? parts1[1] : "0";
        String decimalPart2 = parts2.length > 1 ? parts2[1] : "0";

        // Pad the decimal parts with zeros to make them equal length
        int maxDecimalLength = Math.max(decimalPart1.length(), decimalPart2.length());
        decimalPart1 = String.format("%-" + maxDecimalLength + "s", decimalPart1).replace(' ', '0');
        decimalPart2 = String.format("%-" + maxDecimalLength + "s", decimalPart2).replace(' ', '0');

        // Add the decimal parts
        String decimalSum = addStrings(decimalPart1, decimalPart2);

        // If there's a carry from the decimal addition, adjust the integer part
        int carryFromDecimal = 0;
        if (decimalSum.length() > maxDecimalLength) {
            carryFromDecimal = 1;
            decimalSum = decimalSum.substring(carryFromDecimal, maxDecimalLength + 1);
        }

        // Add the integer parts with any carry from the decimal addition
        String integerSum = addStrings(integerPart1, integerPart2);
        if (carryFromDecimal > 0) {
            integerSum = addStrings(integerSum, "1");
        }

        return integerSum + "." + decimalSum;
    }

    public static void main(String[] args) {
        String num1 = "123";
        String num2 = "456";
        System.out.println("Sum: " + addStrings(num1, num2)); // Output: "579"

        System.out.println("Sum using StringTokenizer: " + addStringsUsingStringTokenizer(num1, num2)); // Output: "579"

        String decimalNum1 = "123.456";
        String decimalNum2 = "456.34";
        System.out.println("Decimal Sum: " + addDecimalStrings(decimalNum1, decimalNum2)); // Output: "579.796"

        String decimalNum3 = "123.4567";
        String decimalNum4 = "456";
        System.out.println("Decimal Sum: " + addDecimalStrings(decimalNum3, decimalNum4)); // Output: "579.4567"

        String decimalNum5 = "0.999";
        String decimalNum6 = "0.999";
        System.out.println("Decimal Sum: " + addDecimalStrings(decimalNum5, decimalNum6)); // Output: "1.998"

    }
}
