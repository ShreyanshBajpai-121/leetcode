class Solution {
    public int change(int amount, int[] coins) {
        int[][]dp=new int[coins.length][amount+1];
        for(int[]rows:dp)Arrays.fill(rows,-1);
        return f(0,coins,amount,dp);
    }
    static int f(int i,int[]coins,int amount,int [][]dp){
        if(i==coins.length){
            if(amount==0) return 1;
            else return 0;
        }
        if(dp[i][amount]!=-1)return dp[i][amount];
        int pick=0;
        if(coins[i]<=amount)
           pick=f(i,coins,amount-coins[i],dp);
        int notpick=f(i+1,coins,amount,dp);
        return dp[i][amount]= pick+notpick;
    }
}