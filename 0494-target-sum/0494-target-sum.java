class Solution {
    public int findTargetSumWays(int[] nums, int target) {
      int sum = 0;
for(int x : nums) sum += x;

int[][] dp = new int[nums.length][2*sum+1];
        for(int[]rows:dp){
        Arrays.fill(rows,-1);
        }
        return f(0,nums,target,dp,sum);
    }
    public int f(int i,int[]nums,int target,int[][]dp,int sum){
        if(i==nums.length){
            if(target==0)return 1;
            else return 0;
        }
        if(Math.abs(target)>sum) return 0;
        if(dp[i][target+sum]!=-1)return dp[i][target+sum];
        int pick=f(i+1,nums,target-nums[i],dp,sum);
        int notpick=f(i+1,nums,target+nums[i],dp,sum);
        return dp[i][target+sum]=pick+notpick;
    }
}