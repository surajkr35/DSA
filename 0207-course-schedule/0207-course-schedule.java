    // ~ Approach 1 - DFS

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        List<Integer>[] graph = new ArrayList[n];
        int[] vis = new int[n];

        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] course : prerequisites){
            int u = course[1];
            int v = course[0];

            graph[u].add(v);
        }

        for(int i = 0; i < n; i++){
            if(vis[i] == 0){
                if(!helper(graph, i, vis)){
                    return false;
                }
            }
        }

        return true;

    }

    private boolean helper(List<Integer>[] graph, int node, int[] vis){
        vis[node] = 1;

        for(int neigh : graph[node]){
            if(vis[neigh] == 1){
                return false;
            }

            else if(vis[neigh] == 0){
                if(!helper(graph, neigh, vis)){
                    return false;
                }
            }
        }

        vis[node] = 2;
        return true;
    }
}


    // ~ Approach 2 - BFS (Toplogical Sorting) , Kahn's Algorith

// class Solution {
//     public boolean canFinish(int numCourses, int[][] prerequisites) {
//         int n = numCourses;
//         List<Integer>[] graph = new ArrayList[n];
//         int[] inDeg = new int[n];

//         for(int i = 0; i < n; i++){
//             graph[i] = new ArrayList<>();
//         }

//         for(int[] course : prerequisites){
//             int u = course[1];
//             int v = course[0];

//             graph[u].add(v);
//             inDeg[v]++;
//         }

//         Queue<Integer> q = new LinkedList<>();
//         int count = 0;

//         for(int i = 0; i < n; i++){
//             if(inDeg[i] == 0){
//                 q.add(i);
//                 count++;
//             }
//         }

//         while(!q.isEmpty()){
//             int node = q.remove();

//             for(int neigh : graph[node]){
//                 inDeg[neigh]--;

//                 if(inDeg[neigh] == 0){
//                     q.add(neigh);
//                     count++;
//                 }
//             }
//         }

//         return count == n;
//     }
// }