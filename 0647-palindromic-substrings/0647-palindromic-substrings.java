class Solution {
    public int countSubstrings(String s) {
        int c=0;
        int n=s.length();
        for(int i=0;i<n;i++){
           c+=f(s,i,i);
           c+=f(s,i,i+1);
        }
        return c;
    }
    static int f(String s,int i,int j){
        int c=0;
        while(i >= 0 && j < s.length()){
            if(s.charAt(i)==s.charAt(j)){ c++;
            i--;
            j++;
            }
            else break;
        }
        return c;
    }
}