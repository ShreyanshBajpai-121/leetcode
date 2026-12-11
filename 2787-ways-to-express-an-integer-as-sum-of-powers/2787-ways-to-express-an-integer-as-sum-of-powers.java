class Solution {
    int mod = 1_000_000_007;
    public int numberOfWays(int n, int x) {
        int[][] dp = new int[n+1][n+1];
for(int[] row : dp){
    Arrays.fill(row, -1);
}
        return f(1,n,x,dp);
    }
    // n is a capacity here 
    public int f(int i,int n,int x,int[][]dp){
        if(n==0)return 1;
        //if pow(i,x)> capacity hame capacity tak chahiyee na ki usse jyada
        if(Math.pow(i,x)>n)return 0;
        if(dp[i][n] != -1) return dp[i][n];
        int pick=f(i+1,n-(int)Math.pow(i,x),x,dp);
        int notpick=f(i+1,n,x,dp);
        return dp[i][n]= (pick+notpick)%mod;
    }
}