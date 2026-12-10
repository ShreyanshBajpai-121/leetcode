class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[]list=new int[1_000_001];

      for(int i=0;i<nums.length;i++){
        list[nums[i]]=i;

      }
      for(int []row:operations){
        int pos=list[row[0]];
        nums[pos]=row[1];
        list[row[1]]=pos;
      }
    
        
      
        return nums;
    }
}