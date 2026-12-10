class Solution {
    public int coinChange(int[] coins, int amount) {
        int[][]dp=new int[coins.length][amount+1];
        int ans = f(0, coins, amount,dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    static int f(int i, int[] coins, int cap,int[][]dp) {
        if (cap == 0) return 0;
        if (i == coins.length) return Integer.MAX_VALUE;
        if(dp[i][cap]!=0)return dp[i][cap];

        int notpick = f(i + 1, coins, cap,dp);

        int pick = Integer.MAX_VALUE;
        if (cap >= coins[i]) {
            int p = f(i, coins, cap - coins[i],dp);
            if (p != Integer.MAX_VALUE)
                pick = 1 + p;
        }

        return dp[i][cap]= Math.min(pick, notpick);
    }
}