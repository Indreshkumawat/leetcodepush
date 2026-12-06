class Solution {
    int dx[];
    int dy[];
    int m;
    int n;
    boolean dfs(int[][] grid1,int[][] grid2, boolean visited[][], int sr, int sc) {
         visited[sr][sc] = true;
        boolean isSubIsland = true;

        if (grid1[sr][sc] == 0) {
            isSubIsland = false;
        }

        for (int i = 0; i < 4; i++) {
            int nx = sr + dx[i];
            int ny = sc + dy[i];

            if (nx >= 0 && nx < m &&
                ny >= 0 && ny < n &&
                grid2[nx][ny] == 1 &&
                !visited[nx][ny]) {

                if (!dfs(grid1, grid2, visited, nx, ny)) {
                    isSubIsland = false;
                }
            }
        }

        return isSubIsland;
    }
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        dx = new int[] { 1, -1, 0, 0 };
        dy = new int[] { 0, 0, 1, -1 };
        m = grid2.length;
        n = grid2[0].length;
        int ans = 0;

        boolean visited[][] = new boolean[m][n];

        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(!visited[i][j] && grid2[i][j] == 1){
                    if(dfs(grid1,grid2,visited,i,j)){
                        ans++;
                    }
                }
            }
        }

        return ans; 
    }
}