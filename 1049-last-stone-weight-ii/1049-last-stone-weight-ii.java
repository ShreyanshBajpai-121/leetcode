class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum=0;
     for(int n:stones)sum+=n;
     int[][]dp=new int[stones.length][sum];
     for(int []row:dp)Arrays.fill(row,-1);
     int best=f(0,stones,sum/2,dp);

  return sum-(best*2);
    }
    static int f(int i,int[]stones,int sum,int[][]dp){
        if(i==stones.length)return 0;
        if(dp[i][sum]!=-1)return dp[i][sum];
        int pick=0;
        if(stones[i]<=sum)
        pick=stones[i]+f(i+1,stones,sum-stones[i],dp);
        int notpick=f(i+1,stones,sum,dp);
        return dp[i][sum]= Math.max(pick,notpick);
    }
}