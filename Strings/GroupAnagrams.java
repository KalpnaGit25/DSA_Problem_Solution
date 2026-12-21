
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {

            char[] arr = s.toCharArray();

            Arrays.sort(arr);

            String key = new String(arr);

            map.putIfAbsent(key, new ArrayList<>());

            map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
    }
}





### LeetCode 49 – Group Anagrams

**Approach:** HashMap + Sorting

**Logic:**
1. Create a HashMap with sorted strings as keys.
2. Convert each string into a character array.
3. Sort the character array.
4. Convert it back into a string to create a unique anagram key.
5. Add the original string to the corresponding HashMap list.
6. Return all HashMap values.

Time Complexity: O(n × k log k)

Space Complexity: O(n × k)

**Important Points:**
- Anagrams contain the same characters with the same frequencies.
- Sorting makes all anagrams identical.
- HashMap groups strings using their sorted representation.
- Output order does not matter.

**Pattern:** Hashing + String Sorting.

