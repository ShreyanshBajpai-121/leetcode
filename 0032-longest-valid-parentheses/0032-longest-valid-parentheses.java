class Solution {
    public int longestValidParentheses(String s) {
        int n=s.length();
        int[]dp=new int[n];
        Arrays.fill(dp,-1);
        int ans = 0;
for(int i = 0; i < n; i++){
    ans = Math.max(ans, f(i,dp,s));
}
return ans;
    }
    public int f(int i,int[]dp,String s){
        if(i<0)return 0;
        char ch=s.charAt(i);
        if(dp[i] != -1) return dp[i];
        if(ch=='(') return dp[i]=0;
        if(i>0)
        if(ch==')'&&s.charAt(i-1)=='('){
            return dp[i]=2+f(i-2,dp,s);
        }
        if(i>0)
        if(ch==')'&&s.charAt(i-1)==')'){
            int j=i-f(i-1,dp,s)-1;
            if (j >= 0 && s.charAt(j) == '(') {
              return dp[i] = f(i-1,dp,s) + 2 + (j > 0 ? f(j-1,dp,s) : 0);
            }  
        }
        return dp[i]=0;
    }
}