class Solution {

    public int compress(char[] chars) {

        int index = 0;

        for (int i = 0; i < chars.length;) {

            char current = chars[i];
            int count = 0;

            while (i < chars.length && chars[i] == current) {
                i++;
                count++;
            }

            chars[index++] = current;

            if (count > 1) {
                for (char c : Integer.toString(count).toCharArray()) {
                    chars[index++] = c;
                }
            }
        }

        return index;
    }

    public static void main(String args[]) {

        String S = "aaabbcccdd";

        char[] arr = S.toCharArray();   // convert String → char[]

        Solution obj = new Solution();  // create object

        int length = obj.compress(arr);

        for (int i = 0; i < length; i++) {
            System.out.print(arr[i]);
        }
    }
}





*-----------------------------------------------------------------------------------------------------*

# String Compression

### Problem
Compress a string by replacing consecutive repeated characters with the character followed by its frequency.

### Example
- Input: `"aaabbccccd"`
- Output: `"a3b2c4d"`

### Approach / Logic
1. Traverse the string using a loop.
2. Initialize `count = 1` for each character.
3. Count consecutive occurrences of the same character.
4. Append the character to the result.
5. If its count is greater than 1, append the count.
6. Continue until the entire string is traversed.

### Key Concept
- Uses **Run-Length Encoding (RLE)**.
- Counts consecutive duplicate characters.
- Uses a single traversal.
- Does not count characters occurring at different positions together.

### Complexity Analysis
- **Time Complexity:** O(n)
- **Auxiliary Space:** O(1) if using in-place modification; otherwise O(n) for a separate output string.
- **Output Space:** O(n)

### Important Edge Cases
- `"abc"` → `"abc"`
- `"aabb"` → `"a2b2"`
- `"aaaa"` → `"a4"`
- `"aaabbba"` → `"a3b3a"`

### Key Takeaway
String Compression is an implementation of Run-Length Encoding (RLE), which reduces repeated consecutive characters into character-frequency pairs.




