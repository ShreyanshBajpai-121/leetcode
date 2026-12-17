class Solution {
    public int minDistance(String word1, String word2) {
        int n1=word1.length();
        int n2=word2.length();
        int[][]dp=new int[n1][n2];
        for(int[]row:dp)Arrays.fill(row,-1);
        return f(n1-1,n2-1,new StringBuilder(word1),new StringBuilder(word2),dp);
    }
    static int f(int i,int j,StringBuilder s1,StringBuilder s2,int[][]dp){
        if(i<0)return j+1;
        if(j<0)return i+1;
        if(s1.charAt(i)==s2.charAt(j))return f(i-1,j-1,s1,s2,dp);
        if(dp[i][j]!=-1)return dp[i][j];
        int replace=1+f(i-1,j-1,s1,s2,dp);
        int remove=1+f(i-1,j,s1,s2,dp);
        int insert=1+f(i,j-1,s1,s2,dp);
        return dp[i][j]=Math.min(replace,Math.min(remove,insert));
    }
}