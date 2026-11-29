class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] == x) {
            return x;
        }

        parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);

        if(rootA != rootB){
            parent[rootA] = rootB;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests){
        parent = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++){
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            if(rootU == rootV){
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for(int[] r : restrictions){
                int x = r[0];
                int y = r[1];

                int rootX = find(x);
                int rootY = find(y);

                if((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)){
                    valid = false;
                    break;
                }
            }
            if(valid){
                union(rootU, rootV);
            }
            
            ans[i] = valid;
        }

        return ans;
    }
}
