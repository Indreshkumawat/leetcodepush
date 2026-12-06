class Solution {
    int dx[];
    int dy[];
    int m;
    int n;
    int area = 0;
    void dfs(int[][] grid, boolean visited[][], int sr, int sc) {
        visited[sr][sc] = true;
        area++;

        for (int i = 0; i < 4; i++) {
            int nx = sr + dx[i];
            int ny = sc + dy[i];
            if (nx >=0 && nx < m && ny >= 0 && ny < n && grid[nx][ny] == 1 && !visited[nx][ny] ) {
                dfs(grid, visited, nx, ny);
            }
        }
    }
    public int maxAreaOfIsland(int[][] grid) {
         dx = new int[] { 1, -1, 0, 0 };
        dy = new int[] { 0, 0, 1, -1 };
        m = grid.length;
        n = grid[0].length;
        int maxArea = 0;

        boolean visited[][] = new boolean[m][n];

        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    area = 0;
                    dfs(grid,visited,i,j);
                    maxArea = Math.max(area,maxArea);
                    
                }
            }
        }

        return maxArea; 
    }
}