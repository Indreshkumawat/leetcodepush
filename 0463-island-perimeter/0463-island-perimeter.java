class Solution {
    int dx[];
    int dy[];
    int ans = 0;
    int m;
    int n;

    void dfs(int[][] grid, boolean visited[][], int sr, int sc) {
        visited[sr][sc] = true;

        for (int i = 0; i < 4; i++) {
            int nx = sr + dx[i];
            int ny = sc + dy[i];
            if (nx < 0 || nx >= m || ny < 0 || ny >= n) {
                ans++;
            }
            else if (grid[nx][ny] == 0) {
                ans++;
            }
            else if (!visited[nx][ny]) {
                dfs(grid, visited, nx, ny);
            }
        }

    }

    public int islandPerimeter(int[][] grid) {
        dx = new int[] { 1, -1, 0, 0 };
        dy = new int[] { 0, 0, 1, -1 };
        m = grid.length;
        n = grid[0].length;
        int sr = -1;
        int sc = -1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    sr = i;
                    sc = j;
                    break;
                }
            }
            if (sr != -1)
                break;
        }

        boolean visited[][] = new boolean[m][n];

        dfs(grid, visited, sr, sc);

        return ans;

    }
}