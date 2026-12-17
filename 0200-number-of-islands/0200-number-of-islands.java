class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length, numOfIslands = 0;
        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && vis[i][j] == false) {
                    numOfIslands++;    
                    dfs(m, n, grid, i, j, vis);
                }
            }
        }
        return numOfIslands;
    }

    public void dfs (int m, int n, char[][] grid, int row, int col, boolean[][] vis) {
        vis[row][col] = true;
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        for (int i = 0; i < 4; i++) {
            int nR = dr[i] + row;
            int nC = dc[i] + col;
            if (nR >= 0 && nR < m && nC >= 0 && nC < n && grid[nR][nC] == '1' && vis[nR][nC] == false) {
                dfs(m, n, grid, nR, nC, vis);
            }
        }
    }
}