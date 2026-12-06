class Solution {
    int dx[];
    int dy[];
    int m;
    int n;
    void dfs(char[][] board, boolean visited[][], int sr, int sc) {
        visited[sr][sc] = true;

        for (int i = 0; i < 4; i++) {
            int nx = sr + dx[i];
            int ny = sc + dy[i];
            if (nx >=0 && nx < m && ny >= 0 && ny < n && board[nx][ny] == 'X' && !visited[nx][ny] ) {
                dfs(board, visited, nx, ny);
            }
        }

    }
    public int countBattleships(char[][] board) {
        dx = new int[] { 1, -1, 0, 0 };
        dy = new int[] { 0, 0, 1, -1 };
        m = board.length;
        n = board[0].length;
        int ans = 0;

        boolean visited[][] = new boolean[m][n];

        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(!visited[i][j] && board[i][j] == 'X'){
                    ans++;
                    dfs(board,visited,i,j);
                }
            }
        }

        return ans;


    }
}