class Solution {
    public int numSquares(int n) {
int[][] dp = new int[(int)Math.sqrt(n)+1][n+1];
        for(int[]row:dp)Arrays.fill(row,-1);
        return f(1,n,dp);
    }
    static int f(int i,int n,int [][]dp){
        if(n==0)return 0;
        if(i*i>n)return Integer.MAX_VALUE;
        if(dp[i][n]!=-1)return dp[i][n];
        int pick=Integer.MAX_VALUE;
       int ans =f(i,n-i*i,dp);
       if(ans!=Integer.MAX_VALUE){
        pick=1+ans;
       }
        int notpick=f(i+1,n,dp);
        return dp[i][n]=Math.min(pick,notpick);
    }
}