import java.util.HashMap;
import java.util.Map;

/** Common string-processing algorithms with explicit edge-case behavior. */
public final class StringAlgorithms {
    private StringAlgorithms() { }

    /** Palindrome check that ignores case and non-letter/digit characters. */
    public static boolean isPalindrome(String text) {
        requireText(text);
        int left = 0, right = text.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) right--;
            if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) return false;
            left++;
            right--;
        }
        return true;
    }

    /** Checks anagrams after ignoring case and non-letter/digit characters. */
    public static boolean areAnagrams(String first, String second) {
        requireText(first);
        requireText(second);
        Map<Integer, Integer> counts = new HashMap<>();
        first.codePoints().filter(Character::isLetterOrDigit)
            .map(Character::toLowerCase).forEach(cp -> counts.merge(cp, 1, Integer::sum));
        second.codePoints().filter(Character::isLetterOrDigit)
            .map(Character::toLowerCase).forEach(cp -> counts.merge(cp, -1, Integer::sum));
        return counts.values().stream().allMatch(count -> count == 0);
    }

    /** Returns the longest common prefix; returns an empty string for no input strings. */
    public static String longestCommonPrefix(String[] words) {
        if (words == null) throw new IllegalArgumentException("Words must not be null");
        if (words.length == 0) return "";
        for (String word : words) requireText(word);
        String prefix = words[0];
        for (int i = 1; i < words.length && !prefix.isEmpty(); i++) {
            while (!words[i].startsWith(prefix)) prefix = prefix.substring(0, prefix.length() - 1);
        }
        return prefix;
    }

    /** Reverses word order and normalizes whitespace to single spaces. */
    public static String reverseWords(String text) {
        requireText(text);
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return "";
        String[] words = trimmed.split("\\s+");
        StringBuilder result = new StringBuilder(text.length());
        for (int i = words.length - 1; i >= 0; i--) {
            if (result.length() > 0) result.append(' ');
            result.append(words[i]);
        }
        return result.toString();
    }

    /** Returns the UTF-16 index of the first non-repeating character, or -1. */
    public static int firstUniqueCharIndex(String text) {
        requireText(text);
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) counts.merge(text.charAt(i), 1, Integer::sum);
        for (int i = 0; i < text.length(); i++) if (counts.get(text.charAt(i)) == 1) return i;
        return -1;
    }

    /** Returns one longest palindromic substring; ties favor the leftmost result. */
    public static String longestPalindromicSubstring(String text) {
        requireText(text);
        if (text.isEmpty()) return "";
        int bestStart = 0, bestLength = 1;
        for (int center = 0; center < text.length(); center++) {
            int odd = expand(text, center, center);
            int even = expand(text, center, center + 1);
            int length = Math.max(odd, even);
            int start = center - (length - 1) / 2;
            if (length > bestLength) {
                bestStart = start;
                bestLength = length;
            }
        }
        return text.substring(bestStart, bestStart + bestLength);
    }

    private static int expand(String text, int left, int right) {
        while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    private static void requireText(String text) {
        if (text == null) throw new IllegalArgumentException("Text must not be null");
    }
}