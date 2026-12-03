class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int[][][] dp = new int[n][n][n];

        for(int[][] row : dp) {
            for(int[] col : row) {
                Arrays.fill(col, Integer.MIN_VALUE);
            }
        }

        int ans = helper(grid, 0, 0, 0, dp);

        return Math.max(0, ans);
    }

    private int helper(int[][] grid, int r1, int c1, int c2, int[][][] dp) {
        int n = grid.length;

        int r2 = r1 + c1 - c2;

        if(r1 >= n || c1 >= n ||
            r2 < 0 || r2 >= n ||
            c2 < 0 || c2 >= n ||
            grid[r1][c1] == -1 ||
            grid[r2][c2] == -1) {

            return -1000000000;
        }

        if(r1 == n - 1 && c1 == n - 1){
            return grid[r1][c1];
        }

        if(dp[r1][c1][c2] != Integer.MIN_VALUE){
            return dp[r1][c1][c2];
        }

        int cherries = grid[r1][c1];

        if(r1 != r2 || c1 != c2){
            cherries += grid[r2][c2];
        }

        int a = helper(grid, r1 + 1, c1, c2, dp);
        int b = helper(grid, r1, c1 + 1, c2, dp);
        int c = helper(grid, r1 + 1, c1, c2 + 1, dp);
        int d = helper(grid, r1, c1 + 1, c2 + 1, dp);

        int best = Math.max(Math.max(a, b), Math.max(c, d));

        return dp[r1][c1][c2] = cherries + best;
    }
}
