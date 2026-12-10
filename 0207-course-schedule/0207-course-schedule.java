class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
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
        int count = 0;

        for(int i = 0; i < n; i++){
            if(inDeg[i] == 0){
                q.add(i);
                count++;
            }
        }

        while(!q.isEmpty()){
            int node = q.remove();

            for(int neigh : graph[node]){
                inDeg[neigh]--;

                if(inDeg[neigh] == 0){
                    q.add(neigh);
                    count++;
                }
            }
        }

        return count == n;
    }
}