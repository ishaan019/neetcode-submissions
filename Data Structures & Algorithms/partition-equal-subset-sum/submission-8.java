class Solution {
    public boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();

        if (sum % 2 != 0) {
            return false;
        }

        // find half subset sum
        int half = sum / 2;

        Boolean[][] dp = new Boolean[nums.length][half + 1];
        // take it  or not take it
        return dfs(0, nums, half, 0, dp);
    }

    private boolean dfs(int i, int[] nums, int totalSum, int currSum, Boolean[][] dp) {
        if (currSum == totalSum) {
            return true;
        }

        if (i >= nums.length) {
            return false;
        }

        if (currSum > totalSum) {
            return false;
        }

        if(dp[i][currSum] != null) {
            return dp[i][currSum];
        }

        // take it
        boolean takeIt = dfs(i + 1, nums, totalSum, currSum + nums[i], dp);

        boolean notTakeIt = dfs(i + 1, nums, totalSum, currSum, dp);

        dp[i][currSum] = takeIt || notTakeIt;

        return dp[i][currSum];
    }
}
