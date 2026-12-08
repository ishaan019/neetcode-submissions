class Solution {
    public int climbStairs(int n) {

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        
        dfs(n, dp);

        return dp[n];
        
    }

    private int dfs(int n, int[] dp) {
        if(n < 0) {
            return 0;
        }

        if(n == 0) {
            return 1;
        }

        if(dp[n] != -1) {
            return dp[n];
        }

        int steps1 = dfs(n - 1, dp);
        int steps2 = dfs(n - 2, dp);

        dp[n] = steps1 + steps2;
        return dp[n];
    }


}
