class Solution {
    // Memoaization
    // public int calculateMinimumHP(int[][] dungeon) {
    //     int m=dungeon.length;
    //     int n=dungeon[0].length;
    //     int[][]dp=new int[m][n];
    //     for(int[]row:dp){
    //         Arrays.fill(row,-1);
    //     }
    //     return f(0,0,dungeon,dp);
    // }
    // public static int f(int i,int j,int[][]dungeon,int [][]dp){
    //     if(i>=dungeon.length||j>=dungeon[0].length)return Integer.MAX_VALUE;
    //     if(i==dungeon.length-1&&j==dungeon[0].length-1)return dp[i][j]=Math.max(1,1-dungeon[i][j]);
    //     int right=f(i,j+1,dungeon,dp);
    //     int down=f(i+1,j,dungeon,dp);
    //     if(dp[i][j]!=-1)return dp[i][j];
    //     return dp[i][j]=Math.max(1,Math.min(right,down)-dungeon[i][j]);
    // }
    // 2.TABULATION
      public int calculateMinimumHP(int[][] dungeon) {
        int m=dungeon.length;
        int n=dungeon[0].length;
        int[][]dp=new int[m][n];
        
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(i==m-1&&j==n-1)dp[m-1][n-1]=Math.max(1,1-dungeon[m-1][n-1]);
                else{
                int right=Integer.MAX_VALUE;
                int bot=Integer.MAX_VALUE;
                if(j<n-1)
               right=dp[i][j+1];
               if(i<m-1)
                 bot=dp[i+1][j];
                dp[i][j]=Math.max(1,Math.min(right,bot)-dungeon[i][j]);
            }
            }
        }
        return dp[0][0];
}
}