class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        List<Integer>[] graph = new ArrayList[n];
        int[] inDeg = new int[n];

        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] course : prerequisites){
            int u = course[1];
            int v = course[0];

            graph[u].add(v);
            inDeg[v]++;
        }

        Queue<Integer> q = new LinkedList<>();
        int[] ans = new int[n];
        int k = 0;

        for(int i = 0; i < n; i++){
            if(inDeg[i] == 0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.remove();
            ans[k++] = node;

            for(int neigh : graph[node]){
                inDeg[neigh]--;

                if(inDeg[neigh] == 0){
                    q.add(neigh);
                }
            }
        }

        if(k == n){
            return ans;
        }

        return new int[0];
    }
}