class Solution {
    // 1.Memoziation
    // public int minimumTotal(List<List<Integer>> triangle) {
    //     int m=triangle.size();
    //    int[][]dp=new int[m][m];
    //    for(int[] row:dp){
    //      Arrays.fill(row,-1);
    //    }
    //    return f(0,0,triangle,dp);
    // }
    // public static int f(int i,int j,List<List<Integer>> t,int[][]dp){
    //     if(i==t.size()-1)return t.get(i).get(j);
    //     if(dp[i][j]!=-1)return dp[i][j];
    //     int left=f(i+1,j,t,dp);
    //     int diagonal=f(i+1,j+1,t,dp);
    //     return dp[i][j]=t.get(i).get(j)+Math.min(left,diagonal);

    // }
    // 2.Tabulation
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int[]dp=new int[m];
        for(int j=0;j<m;j++){
            dp[j]=triangle.get(m-1).get(j);
        }
        for(int i=m-2;i>=0;i--){
            for(int j=0;j<=i;j++){
                dp[j]=triangle.get(i).get(j)+Math.min(dp[j],dp[j+1]);
            }
        }
        return dp[0];
    }
}