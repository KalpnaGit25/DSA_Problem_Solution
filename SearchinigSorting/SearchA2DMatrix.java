class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;

        int low = 0;
        int high = m * n - 1;

        while(low <= high) {

            int mid = low + (high - low) / 2;

            int row = mid / n;
            int col = mid % n;

            if(matrix[row][col] == target) {
                return true;
            }
            else if(matrix[row][col] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return false;
    }
}






### 74. Search a 2D Matrix (Medium)

**Approach:** Binary Search

- Treat the 2D matrix as a virtual 1D sorted array.
- Apply binary search from index `0` to `m*n - 1`.
- Convert the middle index into row and column.

**Important Formulas:**
- `row = mid / n`
- `col = mid % n`

**Complexity:**
- Time: O(log(m × n))
- Space: O(1)

**Key Concepts:**
- Binary Search
- 2D Arrays
- Index Conversion



