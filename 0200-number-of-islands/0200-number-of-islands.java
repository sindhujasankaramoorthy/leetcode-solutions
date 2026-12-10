class Solution {
    public int numIslands(char[][] grid) {
        int co = 0;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for(int i =0 ; i<grid.length; i++) {
            for(int j = 0;j<grid[0].length; j++) {
                if(grid[i][j] == '1') {
                    co++;

                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i,j});
                    grid[i][j] = '0';

                    while(!q.isEmpty()) {
                        int[] curr = q.poll();
                        int r = curr[0];
                        int c = curr[1];

                        for(int d = 0; d < 4; d++) {
                            int nr = r+ dr[d];
                            int nc = c+ dc[d];

                            if(nr >= 0 && nr < grid.length && nc >=0 && nc <grid[0].length && grid[nr][nc] == '1') {
                                grid[nr][nc] = '0';
                                q.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }
        return co;
    }
}