import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Frequency-counting and prefix-sum patterns built around hash maps. */
public final class HashMapAlgorithms {
    private HashMapAlgorithms() { }

    /** Returns indices of two values summing to target, or {-1, -1} when absent. */
    public static int[] twoSum(int[] values, int target) {
        requireArray(values);
        Map<Integer, Integer> previous = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            long complement = (long) target - values[i];
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE
                    && previous.containsKey((int) complement)) {
                return new int[]{previous.get((int) complement), i};
            }
            previous.putIfAbsent(values[i], i);
        }
        return new int[]{-1, -1};
    }

    /** Counts contiguous subarrays whose sum equals target in O(n) expected time. */
    public static long countSubarraysWithSum(int[] values, long target) {
        requireArray(values);
        Map<Long, Long> prefixCounts = new HashMap<>();
        prefixCounts.put(0L, 1L);
        long prefix = 0, result = 0;
        for (int value : values) {
            prefix = Math.addExact(prefix, value);
            result = Math.addExact(result, prefixCounts.getOrDefault(prefix - target, 0L));
            prefixCounts.merge(prefix, 1L, Math::addExact);
        }
        return result;
    }

    /** Returns integer frequencies in first-seen key order. */
    public static Map<Integer, Integer> frequencies(int[] values) {
        requireArray(values);
        Map<Integer, Integer> result = new LinkedHashMap<>();
        for (int value : values) result.merge(value, 1, Integer::sum);
        return result;
    }

    /** Groups anagrams while preserving input order within each group and group order. */
    public static List<List<String>> groupAnagrams(String[] words) {
        if (words == null) throw new IllegalArgumentException("Words must not be null");
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            if (word == null) throw new IllegalArgumentException("Words must not contain null");
            char[] signature = word.toCharArray();
            Arrays.sort(signature);
            groups.computeIfAbsent(new String(signature), ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    private static void requireArray(int[] values) {
        if (values == null) throw new IllegalArgumentException("Array must not be null");
    }
}