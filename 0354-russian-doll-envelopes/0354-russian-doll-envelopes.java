class Solution {
    public int maxEnvelopes(int[][] envelopes) {
      Arrays.sort(envelopes,(a,b)-> (a[0]!=b[0])? Integer.compare(a[0],b[0]):Integer.compare(b[1],a[1]));
        ArrayList<Integer> list=new ArrayList<>();
        for(int []a:envelopes){
            int ele=a[1];
            if(list.size()==0||ele>list.get(list.size()-1))list.add(ele);
            else replace(list,ele);
        }
        return list.size();
        }
        static  void replace(ArrayList<Integer>list,int ele){
            int lo=0;
            int hi=list.size()-1;
            int lb=-1;
            while(lo<=hi){
                int mid=lo+(hi-lo)/2;
                if(list.get(mid)>=ele){
                    lb=mid;
                  hi=mid-1;
                }
                else{
                  lo=mid+1;
                }
            }
            list.set(lb,ele);
        
    }
}