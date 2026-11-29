class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
         List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 0;i<paths.length;i++){
            adj.get(paths[i][0]).add(paths[i][1]);
            adj.get(paths[i][1]).add(paths[i][0]);
        }

        int []ans = new int[n];

        for(int i = 1;i<=n;i++){
            boolean []color = new boolean[4];
            for(int neighbour : adj.get(i)){
                int c = ans[neighbour-1];
                if(c != 0){
                    color[c-1] = true;
                }
            }
            for(int j = 0;j<4;j++){
                if(color[j] == false){
                    ans[i-1] = j+1;
                    break;
                }
            }
        }

        return ans;

    }
}