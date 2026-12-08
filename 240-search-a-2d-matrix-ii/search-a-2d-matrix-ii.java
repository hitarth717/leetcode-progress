class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalRows = matrix.length;
        int row = 0;
        int col = matrix[0].length - 1;

        while (row < totalRows && col >= 0) {
            int current = matrix[row][col];

            if (current == target) return true;

            if (current > target) {
                col--;
            } else {
                row++;
            }
        }
        return false;
    }
}