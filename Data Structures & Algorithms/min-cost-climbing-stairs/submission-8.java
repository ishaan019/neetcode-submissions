class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
    
        return Math.min(dfs(0, cost, dp), dfs(1, cost, dp));
    }

    private int dfs(int i, int[] cost, int[] dp) {
        // Reached or passed the top
        if (i >= cost.length) {
            return 0;
        }

        if(dp[i] != -1) {
            return dp[i];
        }

        int ans = cost[i] + Math.min(
            dfs(i + 1, cost, dp),
            dfs(i + 2, cost, dp)
        );

        dp[i] = ans;

        return ans;
    }
}