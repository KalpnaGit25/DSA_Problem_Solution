
import java.util.*;

public class StackB {

    // Valid Parentheses using Stack
    public static boolean isValid(String str) {

        Stack<Character> s = new Stack<>();

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Opening brackets
            if(ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            }

            else {
                // If stack is empty
                if(s.isEmpty()) {
                    return false;
                }

                // Matching closing brackets
                if((s.peek() == '(' && ch == ')')
                || (s.peek() == '{' && ch == '}')
                || (s.peek() == '[' && ch == ']')) {

                    s.pop();
                }
                else {
                    return false;
                }
            }
        }

        // Check whether stack is empty
        return s.isEmpty();
    }


    public static void main(String args[]) {

        String str = "{[()]}";

        boolean result = isValid(str);

        System.out.println("Valid Parentheses: " + result);
    }
}
