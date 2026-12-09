class Solution {
    boolean[][] vis;

    public void bfs(char[][] board, int i, int j) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i, j});
        vis[i][j] = true;

        int[][] dirs = {
            {-1, 0}, {1, 0},
            {0, -1}, {0, 1}
        };

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for(int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c+ dir[1];

                if((nr >= 0 && nr < board.length && nc >=0 && nc < board[0].length) && board[nr][nc] == 'O' && !vis[nr][nc]) {
                    vis[nr][nc] = true;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
    }

    public void solve(char[][] board) {
        vis = new boolean[board.length][board[0].length];

        for(int i = 0 ; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {
                if((i == 0 || j == 0 || i == board.length-1 ||j == board[0].length-1) && board[i][j] == 'O' && !vis[i][j]) {
                    bfs(board, i, j);
                }
            }
        }

        for(int i =0;i<board.length; i++) {
            for(int j =0;j<board[0].length; j++) {
                if(board[i][j] == 'O' && !vis[i][j] ) {
                    board[i][j] = 'X';
                }
            }
        }
    }
}