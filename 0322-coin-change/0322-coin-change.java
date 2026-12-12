class Solution {
    public int coinChange(int[] coins, int amount) {

        int[][]dp=new int[coins.length][amount+1];
        for(int[]row:dp)Arrays.fill(row,-1);
        int ans = f(0, coins, amount,dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    static int f(int i, int[] coins, int amount,int[][]dp) {
        if (amount == 0) return 0;
        if (i == coins.length) return Integer.MAX_VALUE;
        if(dp[i][amount]!=-1)return dp[i][amount];
         int pick = Integer.MAX_VALUE;
        if (coins[i]<=amount) {
          int res=f(i,coins,amount-coins[i],dp);
            if(res != Integer.MAX_VALUE) 
        pick = 1 + res;
    
        }
       
        int notpick = f(i + 1, coins,amount,dp);

        return dp[i][amount]= Math.min(pick, notpick);
    }
}