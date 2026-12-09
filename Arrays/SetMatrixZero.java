class Solution {
    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        boolean firstRow = false;
        boolean firstCol = false;

        // Check first row
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRow = true;
            }
        }

        // Check first column
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstCol = true;
            }
        }

        // Mark rows and columns
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {

                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Set matrix elements to zero
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {

                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Update first row
        if (firstRow) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

        // Update first column
        if (firstCol) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}

/*
 73. Set Matrix Zeroes

Pattern: Matrix / In-place Modification

Approach:
- Use the first row and first column as markers.
- Store whether the first row and first column originally contain zero using two boolean variables.
- Traverse the remaining matrix.
- If matrix[i][j] == 0, mark:
  - matrix[i][0] = 0, (row marker)
  - matrix[0][j] = 0, (column marker)
- Traverse again and update elements based on markers.
- Finally, update the first row and first column using the boolean flags.

Complexity:
- Time: O(m × n)
- Space: O(1) auxiliary space.

Key Learning:
Use the first row and column to store zero markers instead of creating extra arrays.
    */
