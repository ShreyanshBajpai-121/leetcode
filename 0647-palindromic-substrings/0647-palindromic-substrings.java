class Solution {
    public int countSubstrings(String s) {
    //     int c=0;
    //     int n=s.length();
    //     for(int i=0;i<n;i++){
    //        c+=f(s,i,i);
    //        c+=f(s,i,i+1);
    //     }
    //     return c;
    // }
    // static int f(String s,int i,int j){
    //     int c=0;
    //     while(i >= 0 && j < s.length()){
    //         if(s.charAt(i)==s.charAt(j)){ c++;
    //         i--;
    //         j++;
    //         }
    //         else break;
    //     }
    //     return c;
    // }

    // TABULATION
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
        }
    }
    int c=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(dp[i][j]!=0)c++;
            }
        }
        return c;
    }
    
}