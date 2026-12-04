class Solution {
    boolean dfs(List<List<Integer>> adj,int src,int []state){
        if(state[src] == 1){
            return false;
        }
        if(state[src] == 2){
            return true;
        }

        state[src] = 1;

        for (int neigh : adj.get(src)) {

            if (state[neigh] == 0) {
                if (!dfs(adj, neigh, state)) {
                    return false;
                }
            } 
            else if (state[neigh] == 1) {
                return false;
            }
        }
        state[src] = 2;
        return true;

    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        int state[] = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (!dfs(adj, i, state)) {
                    return false;
                }
            }
        }
        return true;
    }
}