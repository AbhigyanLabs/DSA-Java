import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class HashMapAlgorithmsTest {
    public static void main(String[] args) {
        check(Arrays.equals(new int[]{0, 1}, HashMapAlgorithms.twoSum(new int[]{2, 7, 11, 15}, 9)), "two sum");
        check(Arrays.equals(new int[]{-1, -1}, HashMapAlgorithms.twoSum(new int[]{1, 2}, 8)), "two sum absent");
        check(Arrays.equals(new int[]{0, 1}, HashMapAlgorithms.twoSum(new int[]{3, 3, 4}, 6)), "duplicate values");
        check(HashMapAlgorithms.countSubarraysWithSum(new int[]{1, 1, 1}, 2) == 2, "prefix sum count");
        check(HashMapAlgorithms.countSubarraysWithSum(new int[]{1, -1, 0}, 0) == 3, "zero and negatives");
        Map<Integer, Integer> frequencies = HashMapAlgorithms.frequencies(new int[]{4, 4, -1, 4, -1});
        check(frequencies.get(4) == 3 && frequencies.get(-1) == 2, "frequencies");
        List<List<String>> groups = HashMapAlgorithms.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        check(groups.size() == 3, "group count");
        check(groups.get(0).equals(List.of("eat", "tea", "ate")), "stable first group");
        check(HashMapAlgorithms.groupAnagrams(new String[]{}).isEmpty(), "empty groups");
        System.out.println("All HashMapAlgorithms tests passed.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}