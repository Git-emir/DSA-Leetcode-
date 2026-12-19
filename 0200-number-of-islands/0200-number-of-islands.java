class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean vis[][] = new boolean[n][m];
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    count++;
                    dfs(i, j, grid, vis);
                }
            }
        }
        return count;
    }

    private void dfs(int i, int j, char[][] grid, boolean vis[][]) {
        int n = grid.length;
        int m = grid[0].length;
        vis[i][j] = true;
        int[] dr = { 1, 0, 0, -1 };
        int[] dc = { 0, -1, 1, 0 };
        for (int p = 0; p < 4; p++) {
            int nrow = dr[p] + i;
            int ncol = dc[p] + j;
            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                    grid[nrow][ncol] == '1' && !vis[nrow][ncol]) {
                dfs(nrow, ncol, grid, vis);
            }
        }
    }
}