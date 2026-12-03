class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][][] dp = new int[n][m][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                Arrays.fill(dp[i][j], - 1);
            }
        }

        return helper(grid, 0, 0, m - 1, dp);
    }

    private int helper(int[][] grid, int i, int j1, int j2, int[][][] dp){
        if(j1 < 0 || j1 >= grid[0].length || j2 < 0 || j2 >= grid[0].length){
            return Integer.MIN_VALUE;
        }

        if(i == grid.length - 1){
            if(j1 == j2){
                return grid[i][j1];
            }
            else {
                return grid[i][j1] + grid[i][j2];
            }
        }

        if(dp[i][j1][j2] != -1){
            return dp[i][j1][j2];
        }

        int cherry = 0;
        int max = Integer.MIN_VALUE;

        if(j1 == j2){
            cherry = grid[i][j1];
        }
        else {
            cherry = grid[i][j1] + grid[i][j2];
        }

        for(int dj1 = -1; dj1 <= 1; dj1++){
            for(int dj2 = -1; dj2 <= 1; dj2++){
                int total = cherry + helper(grid, i + 1, j1 + dj1, j2 + dj2, dp);
                max = Math.max(max, total);
            }
        }

        return dp[i][j1][j2] = max;
    }
}