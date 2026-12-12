class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        int n = numCourses;
        List<Integer>[] graph = new ArrayList[n];
        int[] inDeg = new int[n];
        List<Boolean> ans = new ArrayList<>();
        boolean[][] isPrereq = new boolean[n][n];

        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] course : prerequisites){
            int u = course[0];
            int v = course[1];

            graph[u].add(v);
            inDeg[v]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++){
            if(inDeg[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.remove();

            for(int neigh : graph[node]){
                isPrereq[node][neigh] = true;

                for(int i = 0; i < n; i++){
                    if(isPrereq[i][node]){
                        isPrereq[i][neigh] = true;
                    }
                }

                inDeg[neigh]--;

                if(inDeg[neigh] == 0){
                    q.add(neigh);
                }
            }
        }

        for(int[] query : queries){
            int a = query[0];
            int b = query[1];

            ans.add(isPrereq[a][b]);
        }

        return ans;
    }
}