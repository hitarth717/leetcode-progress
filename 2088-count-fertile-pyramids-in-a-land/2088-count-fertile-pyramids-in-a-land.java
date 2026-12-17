class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, grid.length - 1, -1) + count(grid, 0, 1);
    }

    public int count(int[][] grid, int startRow, int dist) {
        int cols = grid[0].length;
        int[] height = new int[cols];
        int sum = 0;

        for (int row = startRow; row >= 0 && row < grid.length; row += dist) {
            int prev = 0;

            for (int col = 0; col < cols; col++) {
                int cur = height[col];

                if (grid[row][col] == 0) {
                    height[col] = 0;
                } else if (col == 0 || col == cols - 1) {
                    height[col] = 1;
                } else {
                    height[col] = 1 + Math.min(cur, Math.min(prev, height[col + 1]));
                }

                sum += Math.max(0, height[col] - 1);
                prev = cur;
            }
        }

        return sum;
    }
}