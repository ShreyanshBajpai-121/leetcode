class Solution {
    public String longestPalindrome(String s) {
    //     String max=s.substring(0,1);
    //     for(int i=0;i<s.length();i++){
    //    String odd=helper(s,i,i);
    //    String even=helper(s,i,i+1);
    //    if(odd.length()>max.length())
    //      max=odd;
    //     if(even.length()>max.length())
    //     max=even;
    // }
    //     return max;
    // }
    //     public  String helper(String s,int left,int right){
    //         while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
    //             left--;
    //             right++;
    //         }
    //         return s.substring(left+1,right);
    // 

    //  TABULATION
    int maxLen=1;
     int n=s.length();
    int[][]dp=new int[n][n];
    for(int i=0;i<n;i++){
        int row=0;
        for(int col=i;col<n;col++,row++){
            if(row==col)dp[row][col]=1;
            else if(s.charAt(col)==s.charAt(row)){
                if(col==row+1)dp[row][col]=2;
                else if(dp[row+1][col-1]!=0)dp[row][col]=dp[row+1][col-1]+2;

            }
            maxLen=Math.max(maxLen,dp[row][col]);
        }
    }
    String ans="";
        for(int i=0;i<n;i++){
        int row=0;
        for(int col=i;col<n;col++,row++){
            if(dp[row][col]==maxLen){ans+=s.substring(row,col+1);
            return ans;
            }
        }
    }
    return " ";
   
    }

        
}