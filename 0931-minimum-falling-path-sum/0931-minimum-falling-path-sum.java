class Solution {

    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;

        int[][] dp = new int[n][n];

        //step 2: base casee uhh

        for(int i=0;i<n;i++) {
            dp[0][i] = matrix[0][i];
        }

        for(int i=1;i<n;i++) {
            for(int j=0;j<n;j++) {
                int top = dp[i-1][j];
                int t_left = Integer.MAX_VALUE;
                int t_right = Integer.MAX_VALUE;

                if(j-1 >= 0 ) {
                    t_left = dp[i-1][j-1];
                }
                if(j+1 < n) {
                    t_right = dp[i-1][j+1];
                }

                dp[i][j] = matrix[i][j] + Math.min( top, Math.min(t_left, t_right));
            }
        }
        int min = Integer.MAX_VALUE;

        for(int i=0;i<n;i++) {
            min = Math.min(dp[n-1][i], min);
        }

        return min;
    }
}