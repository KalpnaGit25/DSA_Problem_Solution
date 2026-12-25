
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        int[] freq = new int[1001];

        // Count frequency of arr1 elements
        for (int num : arr1) {
            freq[num]++;
        }

        int index = 0;

        // Place elements according to arr2 order
        for (int num : arr2) {
            while (freq[num] > 0) {
                arr1[index++] = num;
                freq[num]--;
            }
        }

        // Place remaining elements in ascending order
        for (int i = 0; i < freq.length; i++) {
            while (freq[i] > 0) {
                arr1[index++] = i;
                freq[i]--;
            }
        }

        return arr1;
    }
}





### 1122. Relative Sort Array (Easy)

**Approach:** Frequency Array + Counting Sort

- Count occurrences of elements in `arr1` using a frequency array.
- Traverse `arr2` and insert elements according to its order.
- Add remaining elements in ascending order.
- Return the modified `arr1`.

**Key Concepts:**
- Frequency Counting
- Counting Sort
- Array Traversal

**Complexity:**
- Time: O(n + m + 1001)
- Space: O(1001)

**Important:** Elements in `arr2` follow its given order; remaining elements are sorted in ascending order.
