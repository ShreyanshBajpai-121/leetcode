
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long tot=0;

        for(int i=0;i<n;i++){
            tot+=nums[i];
        }

        long pref=0;
        int c1=1;
        int c2=n-1;
        long min=Long.MAX_VALUE;
        int ans=0;

        for(int i=0;i<n;i++){
            pref+=nums[i];

            long top=pref/c1;
            long bot=0;

            if(c2!=0){
                bot=(tot-pref)/c2;
            }

            if(min>Math.abs(top-bot)){
                ans=i;
                min=Math.abs(top-bot);
            }

            c1++;
            c2--;
        }

        return ans;
    }
}
