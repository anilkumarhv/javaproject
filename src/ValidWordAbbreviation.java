public class ValidWordAbbreviation {

    public static boolean validWordAbbreviation(String word, String abbr) {
        int i = 0, j = 0;
        while (i < word.length() && j < abbr.length()) {
            if (Character.isDigit(abbr.charAt(j))) {
                if (abbr.charAt(j) == '0') return false; // Leading zero is not allowed
                int num = 0;
                while (j < abbr.length() && Character.isDigit(abbr.charAt(j))) {
                    num = num * 10 + (abbr.charAt(j) - '0');
                    j++;
                }
                i += num; // Skip 'num' characters in the word
            } else {
                if (word.charAt(i) != abbr.charAt(j)) return false; // Mismatch
                i++;
                j++;
            }
        }
        return i == word.length() && j == abbr.length(); // Both should reach the end
    }


    public static boolean validWordAbbreviation2(String word, String abbr) {
        return recurs(word, abbr, 0, 0);
    }

    private static boolean recurs(String word, String abbr, int w, int a) {
        if (w == word.length() && a == abbr.length()) {
            return true; // Both reached the end
        }
        if (w < word.length() && a == abbr.length()) {
            return false;
        }
        if (w == word.length() && a < abbr.length()) {
            // If we reached the end of word but not abbr, check if the rest of abbr is all digits
            for (int i = a; i < abbr.length(); i++) {
                if (abbr.charAt(i) != '*')
                    return false;
            }
            return true;
        }

        // char is digit
        if (Character.isDigit(abbr.charAt(a))) {
            int skip = 0;
            while (a < abbr.length() && Character.isDigit(abbr.charAt(a))) {
                skip = skip * 10 + (abbr.charAt(a) - '0');
                a++;
            }
            w += skip; // Skip 'skip' characters in the word
            // if we reach the end of abbr, but not word
            if (w > word.length()) {
                return false;
            }
            return recurs(word, abbr, w, a);
        }

        if (abbr.charAt(a) == '*') {
            return recurs(word, abbr, w, a + 1) || recurs(word, abbr, w + 1, a);
        }

        // character not digit
        if (word.charAt(w) == abbr.charAt(w)) {
            return recurs(word, abbr, a + 1, w + 1);
        }

        return false;
    }

    public static void main(String[] args) {
        String word1 = "internationalization";
        String abbr1 = "i12iz4n";
        System.out.println(validWordAbbreviation(word1, abbr1)); // true

        String word2 = "apple";
        String abbr2 = "a2e";
        System.out.println(validWordAbbreviation(word2, abbr2)); // false

        String word3 = "word";
        String abbr3 = "w0rd";
        System.out.println(validWordAbbreviation(word3, abbr3)); // false

        String word4 = "test";
        String abbr4 = "test***s"; // "test***" == true , "test***s" == false
        System.out.println(validWordAbbreviation2(word4, abbr4)); // true

        String word5 = "test";
        String abbr5 = "*";
        System.out.println(validWordAbbreviation2(word5, abbr5)); // true
    }

    // how would you solve this problem if both strings had digits?

}
