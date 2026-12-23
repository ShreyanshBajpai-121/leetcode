class Solution {
    // 1.MEMOIAZATION
    // public int lengthOfLIS(int[] nums) {
    //     int n=nums.length;
    //     int[][]dp=new int[n][n+1];
    //     for(int[]row:dp)Arrays.fill(row,-1);
    //     return f(0,-1,nums,dp);
    // }
    // static int f(int i,int prev,int[]nums,int[][]dp){
    //     if(i==nums.length)return 0;
    //     if(dp[i][prev+1]!=-1)return dp[i][prev+1];
    //      int notpick=f(i+1,prev,nums,dp);
    //     if(prev!=-1&&nums[i]<=nums[prev]) return dp[i][prev+1]=notpick;
    //     int pick=1+f(i+1,i,nums,dp);
       
    //     return dp[i][prev+1]=Math.max(pick,notpick);
    // }

    // 2.TABULATION
        public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[]dp=new int[n];
        Arrays.fill(dp,1);
        int maxlen=1;
        for(int i=1;i<n;i++){
            int max=0;
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i])max=Math.max(max,dp[j]);
            }
            dp[i]+=max;
            maxlen=Math.max(maxlen,dp[i]);
        }
        return maxlen;
        }
}