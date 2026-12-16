class Solution {
    public int integerBreak(int n) {
        if(n == 2) return 1;
    if(n == 3) return 2;
        return f(2,n);

    }
    static int f(int i, int n){
        if(n==0)return 1;
        if(i>n)return Integer.MIN_VALUE;
        int pick=Integer.MIN_VALUE;
        int ans=f(i,n-i);
        if(ans!=Integer.MIN_VALUE)
         pick=ans*i;
        int notpick=f(i+1,n);
        return Math.max(pick,notpick);
    }
}