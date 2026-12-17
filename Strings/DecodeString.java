import java.util.*;

class Solution {
    public String decodeString(String s) {
        Stack<Integer> numStack = new Stack<>();
        Stack<String> strStack = new Stack<>();

        String curr = "";
        int num = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if (ch == '[') {
                numStack.push(num);
                strStack.push(curr);

                num = 0;
                curr = "";
            }

            else if (ch == ']') {
                int k = numStack.pop();
                String prev = strStack.pop();

                StringBuilder temp = new StringBuilder(prev);

                for (int i = 0; i < k; i++) {
                    temp.append(curr);
                }

                curr = temp.toString();
            }

            else {
                curr += ch;
            }
        }

        return curr;
    }
}



/*

LeetCode 394 – Decode String (Medium)
Approach: Two Stacks (Number Stack + String Stack)

1. Approach

Use two stacks to handle nested brackets.
numStack stores repetition counts.
strStack stores previous strings.
curr stores the current decoded string.
num builds the repetition number.

2. Logic

If digit: Build number using num = num * 10 + (ch - '0').
If [: Push num and curr into their respective stacks, then reset both.
If ]: Pop repetition count k and previous string, repeat curr exactly k times and append it to the previous string.
Otherwise: Append the character to curr.

3. Complexity

- Time Complexity: (O(n * m)) in the general case, where m represents repetition expansion. More precisely, proportional to the size of the decoded output plus parsing work.
- Space Complexity: (O(n + L)), where L is the decoded output length, including stack storage.

4. Important Points

Stack follows LIFO (Last In, First Out).
Handles nested patterns like 3[a2[c]].
ch - '0' converts a digit character into an integer.
num * 10 + digit handles multi-digit numbers like 12[a].
StringBuilder helps construct strings efficiently.
Closing bracket ] triggers decoding of the current substring.

[Key takeaway: Whenever a problem involves nested brackets and repetition, consider using two stacks to remember previous states and repetition counts.]
*/
