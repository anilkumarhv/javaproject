import java.util.Stack;

public class ValidParentheses {
    public static boolean isValid(String s) {
        if (s == null || s.length() % 2 != 0) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static boolean isValidVariation(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else {
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }


    // s = ")())m(s)("
    public static String minRemoveToMakeValid(String s) {
        int extraOpen = 0, totalOpen = 0;
        StringBuilder temp = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == ')') {
                if (extraOpen > 0) {
                    extraOpen--;
                    temp.append(c);
                }
            } else if (c == '(') {
                extraOpen++;
                totalOpen++;
                temp.append(c);
            } else {
                temp.append(c);
            }
        }
        StringBuilder result = new StringBuilder();
        int keep = totalOpen - extraOpen;
        for (char c : temp.toString().toCharArray()) {
            if (c == '(') {
                if (keep > 0) {
                    result.append(c);
                    keep--;
                }
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    // https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/
    public static int minAddToMakeValid(String s) {
        int minAdds = 0, extraOpen = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                extraOpen++;
            } else if (c == ')') {
                if (extraOpen > 0) {
                    extraOpen--;
                } else {
                    minAdds++;
                }
            }
        }
        return minAdds + extraOpen; // extraOpen will be the number of unmatched '('
    }

    // variation to add to make valid parentheses
    public static String minAddToMakeValidVariation(String s) {
        int extraOpen = 0;
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                extraOpen++;
                result.append(c);
            } else if (c == ')') {
                if (extraOpen == 0) {
                    result.append('(');
                    result.append(')');
                } else {
                    extraOpen--;
                    result.append(c);
                }
            } else {
                result.append(c);
            }
        }
        // Add unmatched closing parentheses at the end
        result.append(")".repeat(Math.max(0, extraOpen)));
        return result.toString();
    }

    public static void main(String[] args) {
        String s = "({[]})";
        System.out.println("Is the string valid? " + isValid(s));
        String s1 = "()[]{}";
        System.out.println("Is the string valid? " + isValid(s1));

        String s2 = "(";
        System.out.println("Is the string valid? " + isValid(s2));

        String s3 = "([)]";
        System.out.println("Is the string valid? " + isValidVariation(s3));
        String s4 = "({[()]})";
        System.out.println("Is the string valid? " + isValidVariation(s4));

        String s5 = ")())m(s)(";
        System.out.println("Minimum valid string: " + minRemoveToMakeValid(s5));
        String s6 = "lee(t(c)o)de)";
        System.out.println("Minimum valid string: " + minRemoveToMakeValid(s6));

        String s7 = "())";
        System.out.println("Minimum adds to make valid: " + minAddToMakeValid(s7));
        String s8 = "(((";
        System.out.println("Minimum adds to make valid: " + minAddToMakeValid(s8));
        String s9 = "()(())))(((";
        System.out.println("Minimum adds to make valid: " + minAddToMakeValid(s9));

        String s10 = "(()))((";
        System.out.println("Minimum valid string with variation: " + minAddToMakeValidVariation(s10));
        String s11 = "(()))";
        System.out.println("Minimum valid string with variation: " + minAddToMakeValidVariation(s11));
    }
}
