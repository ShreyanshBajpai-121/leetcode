class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return f(0,nums,target);
    }
    public int f(int i,int[]nums,int target){
        if(i==nums.length){
            if(target==0)return 1;
            else return 0;
        }
        int pick=f(i+1,nums,target-nums[i]);
        int notpick=f(i+1,nums,target+nums[i]);
        return pick+notpick;
    }
}