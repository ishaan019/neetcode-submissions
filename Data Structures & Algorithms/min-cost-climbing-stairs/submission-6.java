class Solution {
    public int minCostClimbingStairs(int[] cost) {

        // cost=[1,2,1,2,1,1,1]
        int n = cost.length;//7

        int[] dp = new int[n];//7
        dp[0] = cost[0];
        dp[1] = cost[1];

        // [1,2,1,2,1,1,1]
        // [1,2,2, , , , ]

        for(int i = 2; i < n; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + cost[i];
        }

        return Math.min(dp[n - 1], dp[n - 2]);
    }
}
