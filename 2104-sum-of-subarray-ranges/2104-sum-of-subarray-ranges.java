class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
      long min=Long.MAX_VALUE;
        long max=Long.MIN_VALUE;
        int pre=0;
        long sum=0;
        for(int i=0;i<n;i++) {
            for(int j=i;j<n;j++){
            pre=nums[j];
            min=Math.min(min,pre);
            max=Math.max(max,pre);
            sum+=max-min;
        }
        min=Long.MAX_VALUE;
        max=Long.MIN_VALUE;
        }
    
    return sum;
    }
}