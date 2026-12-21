
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) return result;

        int[] countS = new int[26];
        int[] countP = new int[26];

        // Frequency of pattern and first window
        for (int i = 0; i < m; i++) {
            countP[p.charAt(i) - 'a']++;
            countS[s.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(countS, countP)) {
            result.add(0);
        }

        // Sliding window
        for (int i = m; i < n; i++) {

            // Add new character
            countS[s.charAt(i) - 'a']++;

            // Remove old character
            countS[s.charAt(i - m) - 'a']--;

            // Compare frequencies
            if (Arrays.equals(countS, countP)) {
                result.add(i - m + 1);
            }
        }

        return result;
    }
}
