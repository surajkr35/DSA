class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(land[i][j] == 1){
                    helper(land, i, j, ans);
                }
            }
        }

        return ans.toArray(new int[0][]);
    }

    private void helper(int[][] land, int row, int col, List<int[]> ans){
        int maxRow = row;
        int maxCol = col;

        while(maxRow + 1 < land.length && land[maxRow + 1][col] == 1){
            maxRow++;
        }

        while(maxCol + 1 < land[0].length && land[row][maxCol + 1] == 1){
            maxCol++;
        }

        for(int i = row; i <= maxRow; i++){
            for(int j = col; j <= maxCol; j++){
                land[i][j] = 0;
            }
        }

        ans.add(new int[]{row, col, maxRow, maxCol});
    }
}