import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class RansomProblem {

    public static void main(String[] args) {

        String ransomNote5 = "aa";
        String magazine5 = "aab";
        System.out.println("Can construct 'aa' from 'aab'? " + isRansomNotePossible(magazine5, ransomNote5));

        // Test cases
        String ransomNote1 = "a";
        String magazine1 = "b";
        System.out.println("Can construct 'a' from 'b'? " + canConstruct(ransomNote1, magazine1)); // Expected: false

        String ransomNote2 = "aa";
        String magazine2 = "LLProblem";
        System.out.println("Can construct 'aa' from 'ab'? " + canConstruct(ransomNote2, magazine2)); // Expected: false

        String ransomNote3 = "aa";
        String magazine3 = "aab";
        System.out.println("Can construct 'aa' from 'aab'? " + canConstruct(ransomNote3, magazine3)); // Expected: true

        String ransomNote4 = "givemenow";
        String magazine4 = "iwillgivemenow";
        System.out.println("Can construct 'givemenow' from 'iwillgivemenow'? " + canConstruct(ransomNote4, magazine4)); // Expected: true

        String ransomNote = "aa";
        String magazine = "aab";
        printRansomNote(magazine, ransomNote);
        printRansomNote(magazine2, ransomNote2);


    }

    // here i want tu use java 8 features like streams, lambda expressions, etc.
    static void printRansomNote(String magazine, String ransomNote) {
        // If the ransom note is longer than the magazine, it's impossible to construct.
        if (ransomNote.length() > magazine.length()) {
            System.out.println("No");
            return;
        }

        Map<Character, Long> chars = magazine.toLowerCase().chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        chars.forEach((k, v) -> {
            System.out.println(k + " : " + v);
        });


        ransomNote.toLowerCase().chars().mapToObj(c -> (char) c)
                .forEach(c -> {
                    if (chars.getOrDefault(c, 0L) == 0) {
                        System.out.println("No");
                        return;
                    }
                    chars.put(c, chars.get(c) - 1);
                });
        System.out.println("Yes");
    }

    static boolean isRansomNotePossible(String magazine, String ransomNote) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

        // Create a frequency map of characters in the magazine.
        Map<Character, Integer> magazineChars = new HashMap<>();
        for (char c : magazine.toCharArray()) {
            magazineChars.put(c, magazineChars.getOrDefault(c, 0) + 1);
        }

        // Check if the ransom note can be constructed.
        for (char c : ransomNote.toCharArray()) {
            int countInMagazine = magazineChars.getOrDefault(c, 0);
            // If the character is not in the magazine or we've run out of it, return false.
            if (countInMagazine == 0) {
                return false;
            }
            // Decrement the count for the used character.
            magazineChars.put(c, countInMagazine - 1);
        }

        // If we've successfully checked all characters, the note can be constructed.
        return true;
    }

    /**
     * Determines if a ransom note can be constructed from the letters in a magazine.
     * This implementation uses a frequency map and is compatible with Java 8.
     *
     * @param ransomNote The string for the ransom note.
     * @param magazine   The string for the magazine.
     * @return True if the ransom note can be constructed, false otherwise.
     */
    public static boolean canConstruct(String ransomNote, String magazine) {
        // If the ransom note is longer than the magazine, it's impossible to construct.
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

        // Create a frequency map of characters in the magazine.
        Map<Character, Integer> magazineChars = new HashMap<>();
        for (char c : magazine.toCharArray()) {
            magazineChars.put(c, magazineChars.getOrDefault(c, 0) + 1);
        }

        // Check if the ransom note can be constructed.
        for (char c : ransomNote.toCharArray()) {
            int countInMagazine = magazineChars.getOrDefault(c, 0);
            // If the character is not in the magazine or we've run out of it, return false.
            if (countInMagazine == 0) {
                return false;
            }
            // Decrement the count for the used character.
            magazineChars.put(c, countInMagazine - 1);
        }

        // If we've successfully checked all characters, the note can be constructed.
        return true;
    }
}
