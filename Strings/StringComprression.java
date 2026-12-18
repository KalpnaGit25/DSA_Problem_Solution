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



