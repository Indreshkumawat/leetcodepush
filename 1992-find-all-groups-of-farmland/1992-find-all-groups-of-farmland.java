class Solution {
    int dx[];
    int dy[];
    int m;
    int n;
    int leftR;
    int leftC;
    int rightR;
    int rightC;

    void dfs(int[][] land, boolean visited[][], int sr, int sc) {
        visited[sr][sc] = true;
        leftR = Math.min(leftR, sr);
        leftC = Math.min(leftC, sc);
        rightR = Math.max(rightR, sr);
        rightC = Math.max(rightC, sc);

        for (int i = 0; i < 4; i++) {
            int nx = sr + dx[i];
            int ny = sc + dy[i];
            if (nx >= 0 && nx < m && ny >= 0 && ny < n && land[nx][ny] == 1 && !visited[nx][ny]) {
                dfs(land, visited, nx, ny);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> ans = new ArrayList<>();
        dx = new int[] { 1, -1, 0, 0 };
        dy = new int[] { 0, 0, 1, -1 };
        m = land.length;
        n = land[0].length;

        boolean visited[][] = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j] && land[i][j] == 1) {
                    leftR = m;
                    leftC = n;
                    rightR = -1;
                    rightC = -1;
                    dfs(land, visited, i, j);
                    ans.add(new int[] { leftR, leftC, rightR, rightC });

                }
            }
        }

        int[][] res = new int[ans.size()][4];

        int i = 0;

        for (int[] arr : ans) {
            res[i++] = arr;
        }
        return res;
    }
}