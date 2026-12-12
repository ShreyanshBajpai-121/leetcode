class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        int[][]dp=new int [m][n];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return f(m-1,n-1,new StringBuilder(text1),new StringBuilder(text2),dp);

    }
    static int f(int i,int j,StringBuilder a,StringBuilder b,int[][]dp){
      
      if(i<0||j<0)return 0;
      if(dp[i][j]!=-1)return dp[i][j];
      if(a.charAt(i)==b.charAt(j))return 1+f(i-1,j-1,a,b,dp);

      else{
        int pick1=f(i-1,j,a,b,dp);
        int pick2=f(i,j-1,a,b,dp);
        return dp[i][j]=Math.max(pick1,pick2);
      }
    }
}