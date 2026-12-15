class Solution {
    public int[][] findFarmland(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        List<int[]> land = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0)
                 continue;
                if (r > 0 && grid[r - 1][c] == 1) 
                 continue;
                if (c > 0 && grid[r][c - 1] == 1)
                 continue; 

                int r2 = r, c2 = c;
                while (r2 + 1 < m && grid[r2 + 1][c] == 1) 
                 r2++;
                while (c2 + 1 < n && grid[r][c2 + 1] == 1)
                 c2++;

                land.add(new int[]{r, c, r2, c2});
            }
        }
        return land.toArray(new int[0][]);
    }
}