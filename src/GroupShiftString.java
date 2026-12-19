import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupShiftString {
    public List<List<String>> groupStrings(String[] strings) {

        Map<String, List<String>> map = new HashMap<>();
        for (String str : strings) {
            String key = leftShiftKey(str);
            System.out.println("String: " + str + ", Key: " + key);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    private String leftShiftKey(String str) {

        int leftOffset = str.charAt(0) - 'a';
        StringBuilder key = new StringBuilder();
        for (char c : str.toCharArray()) {
            // first option
            int shiftedChar = c - leftOffset + 26;
            if (shiftedChar > 122) {
                shiftedChar -= 26;
            }

            // second option
//            int shiftedChar = (c - leftOffset + 26) % 26 + 'a';


            key.append(shiftedChar);
        }
        return key.toString();
    }

    public List<List<String>> groupStrings1(String[] strings) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strings) {
            String key = rightShiftKey(str);
            System.out.println("String: " + str + ", Key: " + key);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    private String rightShiftKey(String str) {
        if (str.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < str.length(); i++) {
            int diff = (str.charAt(i) - str.charAt(i - 1));
            if (diff < 0) {
                diff += 26; // Adjust for negative difference
            }
            sb.append(diff).append(",");
        }
        return sb.toString();
    }


    public static void main(String[] args) {
        GroupShiftString groupShiftString = new GroupShiftString();
        String[] strings = {"abc", "bcd", "acef", "xyz", "az", "ba", "a", "z"};
        List<List<String>> result = groupShiftString.groupStrings(strings);
        System.out.println("Grouped Strings: " + result);

        List<List<String>> result1 = groupShiftString.groupStrings1(strings);
        System.out.println("Grouped Strings with Right Shift Key: " + result1);

        // Example of rotational cipher
        String input = "abc-123XYZ";
        int rotationalFactor = 3; // Example rotational factor
        String rotated = rotationalCipher(input, rotationalFactor);
        System.out.println("Rotational Cipher Result: " + rotated);
    }


    // if suppose if they given rotational ciper

    private static String rotationalCipher(String input, int rotationalFactor) {
        if (rotationalFactor == 0) {
            return input; // No rotation needed
        }
        StringBuilder result = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                int newDigit = (c - '0' + rotationalFactor) % 10 + '0';
                result.append((char) newDigit);
            } else if (Character.isLowerCase(c)) {
                int newChar = (c - 'a' + rotationalFactor) % 26 + 'a';
                result.append((char) newChar);
            } else if (Character.isUpperCase(c)) {
                int newChar = (c - 'A' + rotationalFactor) % 26 + 'A';
                result.append((char) newChar);
            } else {
                result.append(c); // Non-alphanumeric characters remain unchanged
            }
        }

        return result.toString();
    }


}
