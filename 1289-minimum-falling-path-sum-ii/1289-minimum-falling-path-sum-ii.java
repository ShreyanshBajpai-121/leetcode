class Solution {
    // int this ham same column nhi use lawa waki sare column ki minimum
    // /value add krenge
    // public int minFallingPathSum(int[][] grid) {
    //     // 1. MEMOIAZATION
    //     int n=grid.length;
    //     int[][]dp=new int[n][n];
    //     for(int[]row:dp){
    //         Arrays.fill(row,-1);
    //     }
    //     int min=Integer.MAX_VALUE;
    //     for(int j=0;j<n;j++){
    //     min=Math.min (min,f(0,j,grid,dp));
    //     }
    //      return min;
    // }
   
    // public static int f(int i,int j,int[][]grid,int[][] dp){
    //       if(j < 0 || j >= grid.length) return Integer.MAX_VALUE;
    //  if(i == grid.length-1) return grid[i][j];
    //     if(dp[i][j]!=-1)return dp[i][j];
    //   int min=Integer.MAX_VALUE;
    //   for(int k=0;k<grid.length;k++){
    //     if(k!=j)
    //     min=Math.min(min,f(i+1,k,grid,dp));
    //   }
    //   return dp[i][j]=grid[i][j]+min;
    // }
    public int minFallingPathSum(int[][] grid) {
        // 1. MEMOIAZATION
        int n=grid.length;
        int[][]dp=new int[n][n];
       for(int j=0;j<n;j++){
        dp[n-1][j]=grid[n-1][j];
       }
       for(int i=n-2;i>=0;i--){
        for(int j=0;j<n;j++){
            int min=Integer.MAX_VALUE;
            for(int k=0;k<n;k++){
                if(k!=j)
                min=Math.min(min,dp[i+1][k]);

            }
            dp[i][j]=grid[i][j]+min;
        }
       }
       int ans=Integer.MAX_VALUE;
       for(int j=0;j<n;j++){
        ans=Math.min(ans,dp[0][j]);
       }
       return ans;
    }

}