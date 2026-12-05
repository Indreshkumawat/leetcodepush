class Solution {
    int dx[];
    int dy[];
    int srcColor;
    int m;
    int n;

    void dfs(int[][] image, boolean visited[][], int sr, int sc, int color) {
        visited[sr][sc] = true;

        if (image[sr][sc] == srcColor) {
            image[sr][sc] = color;
            for (int i = 0; i < 4; i++) {
                int nx = sr + dx[i];
                int ny = sc + dy[i];
                if(nx >=0 && nx < m && ny>=0 && ny < n && !visited[nx][ny]){
                    dfs(image,visited,nx,ny,color);
                }
            }
        }

    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        

        srcColor = image[sr][sc];

        dx = new int[] { 1, -1, 0, 0 };
        dy = new int[] { 0, 0, 1, -1 };
        
        m = image.length;
        n = image[0].length;

        boolean visited[][] = new boolean[m][n];

        dfs(image, visited, sr, sc, color);

        return image;

    }
}