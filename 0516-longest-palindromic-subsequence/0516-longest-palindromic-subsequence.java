class Solution {
    // 1.MEMOAOZATION

    // public int longestPalindromeSubseq(String s) {

    //     int m=s.length();
    //    StringBuilder sb=new StringBuilder(s);
    //    sb.reverse();
    //    int [][]dp=new int[m][m];
    //    for(int[]row:dp)Arrays.fill(row,-1);
    //    return f(m-1,m-1,new StringBuilder(s),sb,dp);
    // }
    // static int f(int i,int j ,StringBuilder a,StringBuilder b, int[][]dp){
    //     if(i<0||j<0)return 0;
    //     if(a.charAt(i)==b.charAt(j))return 1+f(i-1,j-1,a,b,dp);
    //     if(dp[i][j]!=-1)return dp[i][j];
    //     int pick1=f(i-1,j,a,b,dp);
    //     int pick2=f(i,j-1,a,b,dp);
    //     return dp[i][j]=Math.max(pick1,pick2);

    // }

    // 2.TABULATION
     public int longestPalindromeSubseq(String s) {

        int m=s.length();
       StringBuilder sb=new StringBuilder(s);
       sb.reverse();
       int [][]dp=new int[m][m];
       for(int i=0;i<m;i++){
        for(int j=0;j<m;j++){
            int x=(i-1>=0&&j-1>=0) ? dp[i-1][j-1]: 0;
            int y=(i-1>=0)? dp[i-1][j]:0;
            int z=(j-1>=0)? dp[i][j-1] :0;
            if(s.charAt(i)==sb.charAt(j))dp[i][j]=1+x;
            else dp[i][j]=Math.max(y,z);
        }
       }
        return dp[m-1][m-1];
       }
}