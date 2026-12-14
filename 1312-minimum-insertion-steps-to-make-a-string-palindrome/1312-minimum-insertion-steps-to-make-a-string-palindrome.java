class Solution {
    public int minInsertions(String s) {
        int m=s.length();
       StringBuilder sb=new StringBuilder(s);
       sb.reverse();
       int [][]dp=new int[m][m];
       for(int[]row:dp)Arrays.fill(row,-1);
       int ans=f(m-1,m-1,new StringBuilder(s),sb,dp);
       return s.length()-ans;
    }
    static int f(int i,int j ,StringBuilder a,StringBuilder b, int[][]dp){
        if(i<0||j<0)return 0;
        if(a.charAt(i)==b.charAt(j))return 1+f(i-1,j-1,a,b,dp);
        if(dp[i][j]!=-1)return dp[i][j];
        int pick1=f(i-1,j,a,b,dp);
        int pick2=f(i,j-1,a,b,dp);
        return dp[i][j]=Math.max(pick1,pick2);
    }
}