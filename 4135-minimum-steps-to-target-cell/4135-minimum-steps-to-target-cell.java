class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] vis = new int[m][n];

        for(int i = 0; i < m; i++){
            Arrays.fill(vis[i], -1);
        }

        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                boolean ok = false;

                if(i == 0 && (grid[i][j] & 1) != 0){
                    ok = true;
                }
                if(j == n - 1 && (grid[i][j] & 2) != 0){
                    ok = true;
                }
                if(i == m - 1 && (grid[i][j] & 4) != 0){
                    ok = true;
                }
                if(j == 0 && (grid[i][j] & 8) != 0){
                    ok = true;
                }

                if(ok){
                    vis[i][j] = 1;
                    q.add(new int[] {i, j});
                }
            }
        }

        int[] r = {-1, 0, 1, 0};
        int[] c = {0, 1, 0, -1};
        int[] d = {1, 2, 4, 8};

        while(!q.isEmpty()){
            int[] temp = q.remove();

            int i = temp[0];
            int j = temp[1];

            if(i == target[0] && j == target[1]){
                return vis[i][j];
            }

            for(int k = 0; k < 4; k++){
                if((grid[i][j] & d[k]) == 0){
                    continue;
                }

                int ni = i + r[k];
                int nj = j + c[k];

                if(ni < 0 || nj< 0 || ni >= m || nj >= n){
                    continue;
                }

                if(vis[ni][nj] != -1){
                    continue;
                }

                vis[ni][nj] = vis[i][j] + 1;
                q.add(new int[] {ni, nj});
            }
        }

        return -1;
    }
}