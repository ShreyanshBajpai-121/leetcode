class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int m=str1.length();
        int n=str2.length();
        int[][]dp=new int[m+1][n+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1))dp[i][j]=1+dp[i-1][j-1];
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }

            }
        }
       StringBuilder sb=new StringBuilder();
       int i=m,j=n;
       while(i>0&&j>0){
        if(str1.charAt(i-1)==str2.charAt(j-1)){
            sb.append(str1.charAt(i-1));
            i--;
            j--;
        }else{
            if(dp[i-1][j]>dp[i][j-1])i--;
            else j--;
        }
       }
       String ans=sb.reverse().toString();
       int k=0;
        i=0;
        j=0;
       String fin="";
       while(k<ans.length()){
        if(ans.charAt(k)==str1.charAt(i)&&ans.charAt(k)==str2.charAt(j)){
            fin+=ans.charAt(k);
            k++;
            i++;
            j++;
        }else if(ans.charAt(k)!=str1.charAt(i)){
            fin+=str1.charAt(i);
            i++;
        }else if(ans.charAt(k)!=str2.charAt(j)){
            fin+=str2.charAt(j);
            j++;
        }
       }
       while(i<m){
       fin+=str1.charAt(i);
       i++;
       }
       while(j<n){
        fin+=str2.charAt(j);
        j++;
       }
       return fin;
    }
}