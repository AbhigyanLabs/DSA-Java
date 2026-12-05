public final class StringAlgorithmsTest {
    public static void main(String[] args) {
        check(StringAlgorithms.isPalindrome("A man, a plan, a canal: Panama"), "normalized palindrome");
        check(!StringAlgorithms.isPalindrome("Java"), "not a palindrome");
        check(StringAlgorithms.areAnagrams("Dormitory", "Dirty room!!"), "anagram normalization");
        check(!StringAlgorithms.areAnagrams("abc", "abcc"), "different frequencies");
        check("fl".equals(StringAlgorithms.longestCommonPrefix(new String[]{"flower", "flow", "flight"})), "prefix");
        check("".equals(StringAlgorithms.longestCommonPrefix(new String[]{})), "empty prefix input");
        check("blue is sky the".equals(StringAlgorithms.reverseWords("  the   sky is blue  ")), "reverse words");
        check(StringAlgorithms.firstUniqueCharIndex("leetcode") == 0, "first unique");
        check(StringAlgorithms.firstUniqueCharIndex("aabb") == -1, "no unique character");
        check("bab".equals(StringAlgorithms.longestPalindromicSubstring("babad")), "longest palindrome tie");
        check("bb".equals(StringAlgorithms.longestPalindromicSubstring("cbbd")), "even palindrome");
        check("".equals(StringAlgorithms.longestPalindromicSubstring("")), "empty palindrome input");
        System.out.println("All StringAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}