class Solution {
    // 1.Memoiazation
//     public int minFallingPathSum(int[][] matrix) {
//         int n=matrix.length;
//         int[][]dp=new int[n][n];
//         for(int[]row:dp){
//             Arrays.fill(row,-1);

//         }
//       int ans = Integer.MAX_VALUE;

//    for(int j=0; j<n; j++) {
//     ans = Math.min(ans, f(0,j,matrix,dp));
// }

// return ans;
//     }
//     public static int f(int i,int j,int[][]matrix,int[][]dp){
//       if(j < 0 || j >= matrix.length) return Integer.MAX_VALUE;
//      if(i == matrix.length-1) return matrix[i][j];
//         if(dp[i][j]!=-1)return dp[i][j];
//         int left=f(i+1,j-1,matrix,dp);
//         int bot=f(i+1,j,matrix,dp);
//         int right=f(i+1,j+1,matrix,dp);
//         return dp[i][j]=matrix[i][j]+Math.min(left,Math.min(bot,right));
//     }
    // 2.Tabulation
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[][]dp=new int[n][n];
        for(int j=0;j<n;j++){
       dp[n-1][j]=matrix[n-1][j];
        }
        for(int i=n-2;i>=0;i--){
            for(int j=0;j<n;j++){
                  int left = Integer.MAX_VALUE;
                int right = Integer.MAX_VALUE;
                if(j>0)
                     left=dp[i+1][j-1];
                   int bot=dp[i+1][j];
                
                if(j<n-1){
                    right=dp[i+1][j+1];
                }
                dp[i][j]=matrix[i][j]+Math.min(left,Math.min(bot,right));
            }
        }
        int min=Integer.MAX_VALUE;
        for(int j=0;j<n;j++){
            min=Math.min(min,dp[0][j]);
        }
        return min;
    }
}