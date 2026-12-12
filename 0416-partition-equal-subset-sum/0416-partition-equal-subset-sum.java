class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int n:nums)sum+=n;
        int[][]dp=new int[nums.length][sum+1];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        if(sum % 2 != 0) return false;
        sum/=2;
        return f(0,sum,nums,dp);
    }
    public boolean f(int i, int sum, int[]nums,int[][]dp){
        if(i==nums.length)return false;
        if(sum==0)return true;
       if(dp[i][sum] != -1) return dp[i][sum] == 1;
       boolean pick=false;
       if(nums[i]<=sum)
      pick=f(i+1,sum-nums[i],nums,dp);
        boolean notpick=f(i+1,sum,nums,dp);
        dp[i][sum]= (pick||notpick)?1:0;
        return dp[i][sum] == 1;
    }
}