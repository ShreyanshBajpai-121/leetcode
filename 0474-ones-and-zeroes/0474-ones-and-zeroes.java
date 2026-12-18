class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
             int[][][]dp=new int[strs.length][m+1][n+1];
             for(int[][]mat:dp){
        for(int []row:mat)Arrays.fill(row,-1);
             }
        return f(0,strs,m,n,dp);
    }
    static int f(int i,String[]str,int m, int n,int [][][]dp){

   if(i==str.length)return 0;
        int zeros = 0;
       int ones = 0;
       if(dp[i][m][n]!=-1)return dp[i][m][n];

for(char ch : str[i].toCharArray()) {
    if(ch == '0') zeros++;
    else ones++;
}
int pick=Integer.MIN_VALUE;
if(zeros<=m&&ones<=n)
        pick=1+f(i+1,str,m-zeros,n-ones,dp);
        int notpick=f(i+1,str,m,n,dp);
        return dp[i][m][n]= Math.max(pick,notpick);
    }
}