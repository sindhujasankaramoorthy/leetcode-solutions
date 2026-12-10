class Solution {
    static int[][] dirs = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    public int numEnclaves(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[n][m];

        for(int i = 0 ; i < n ; i++) {
            if(grid[i][0] == 1) {
                vis[i][0] = true;
                q.offer(new int[]{i, 0});
            }
            
            if(grid[i][m - 1] == 1) {
                q.offer(new int[]{i, m - 1});
                vis[i][m - 1] = true;
            }
        }

        for(int i = 0; i < m; i++) {
            if(grid[0][i] == 1) {
                vis[0][i] = true;
                q.offer(new int[]{0, i});
            }
            
            if(grid[n-1][i] == 1) {
                q.offer(new int[]{n - 1, i});
                vis[n - 1][i] = true;
            }
        }

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for(int[] dir: dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(nr >= 0 && nr < n && nc >= 0 && nc < m && !vis[nr][nc] && grid[nr][nc] ==1) {
                    q.offer(new int[]{nr, nc});
                    vis[nr][nc] = true;
                }
            }
        }

        int c = 0;

        for(int i = 0 ; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(!vis[i][j] && grid[i][j] == 1) {
                    c++;
                }
            }
        }
        return c;
    }
}