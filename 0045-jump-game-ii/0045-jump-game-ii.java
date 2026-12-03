class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        Arrays.fill(dp, -1);
        return f(nums, dp, 0);
    }

    int f(int[] arr, int[] dp, int i) {

        if (i >= arr.length - 1) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int min = Integer.MAX_VALUE;

        for (int j = 1; j <= arr[i]; j++) {

            if (i + j < arr.length) {
                

                int ans = f(arr, dp, i + j);
                if (ans != Integer.MAX_VALUE) {
    min = Math.min(min, ans + 1);
}

               if (ans != Integer.MAX_VALUE) {
    min = Math.min(min, ans + 1);
}
            }
        }

        return dp[i] = min;
    }
}