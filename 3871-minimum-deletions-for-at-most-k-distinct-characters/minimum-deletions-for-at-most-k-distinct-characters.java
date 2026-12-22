import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Integer> counts = new ArrayList<>(freq.values());
        Collections.sort(counts);

        int deletions = 0;
        int remove = Math.max(0, counts.size() - k);

        for (int i = 0; i < remove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}