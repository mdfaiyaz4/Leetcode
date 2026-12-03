class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;int up = 0, left = 0;
        int dp[][] = new int[n][m];
        // for(int i[]: dp){
        //     Arrays.fill(i,0);
        // }
        for(int i=0; i<n;i++){
            for(int j=0; j<m;j++){
                if(i == 0 && j == 0) dp[i][j] = grid[i][j];
                else {
                    if(i>0)
                     up = grid[i][j] + dp[i-1][j];
                    else{
                        up = Integer.MAX_VALUE/2;
                    }
                    if(j>0)
                    left = grid[i][j] + dp[i][j-1];
                    else
                    left = Integer.MAX_VALUE/2;
                    dp[i][j] = Math.min(up,left);
                }
                
            }
        }
        return dp[n-1][m-1];
    }
}
//     int helper(int i,int j , int[][] grid,int dp[][]){
//         if(i == 0 && j==0) return grid[i][j];
//         if(i < 0 || j<0) return Integer.MAX_VALUE/2;
//         if(dp[i][j] != -1) return dp[i][j];

//         int up = grid[i][j] + helper(i-1,j,grid,dp);
//         int left = grid[i][j] + helper(i,j-1,grid,dp);
//         return dp[i][j] = Math.min(up,left);
//     }
// }