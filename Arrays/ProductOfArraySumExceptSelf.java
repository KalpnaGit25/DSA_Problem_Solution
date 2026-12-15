import java.util.*;

class Solution {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        //  Prefix product
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        // Suffix product
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = answer[i] * suffix;
            suffix = suffix * nums[i];
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution obj = new Solution();
        int[] result = obj.productExceptSelf(nums);

        System.out.println("Product of array except self:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}

### 238. Product of Array Except Self

**Approach:** Prefix & Suffix Product

- Calculate prefix products using the answer array.
- Traverse backwards to calculate suffix products.
- Multiply prefix and suffix to get the final answer.
- No division operation used.
- Handles zero and negative numbers.

**Complexity:**
- Time: O(n)
- Auxiliary Space: O(1) (excluding output array).

**Key Learning:** Use prefix and suffix products to avoid repeated multiplication.
