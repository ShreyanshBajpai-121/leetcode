
class Solution {
    public int numDecodings(String s) {
        int n = s.length();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return f(s, 0, dp);
    }

    public int f(String s, int i, int[] dp) {

        if (i == s.length()) return 1;

        if (s.charAt(i) == '0') return 0;

        if (dp[i] != -1) return dp[i];

        // Take one digit
        int a = f(s, i + 1, dp);

        // Take two digits
        int b = 0;

        if (i + 1 < s.length()) {
            int num = Integer.parseInt(s.substring(i, i + 2));

            if (num >= 10 && num <= 26) {
                b = f(s, i + 2, dp);
            }
        }

        return dp[i] = a + b;
    }
}
