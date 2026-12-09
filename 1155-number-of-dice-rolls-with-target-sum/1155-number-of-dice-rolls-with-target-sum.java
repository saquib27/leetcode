class Solution {

    public int helper(int dice, int faces, int target, int[][] dp) {

        if (dice == 0 && target == 0) {
            return 1;
        }
        if (dice == 0 || target < 0) {
            return 0;
        }
        if (dp[dice][target] != -1) {
            return dp[dice][target];
        }

        int totalCount = 0;
        int modulo = 1000_000_007;

        for (int face = 1; face <= faces; face++) {
            int count = helper(dice - 1, faces, target - face, dp);
            totalCount = (totalCount + count) % modulo;
        }

        dp[dice][target] = totalCount;
        return totalCount;
    }

    public int numRollsToTarget(int n, int k, int target) {
        
        int[][] dp = new int[n + 1][target + 1];

        for (int dice = 0; dice <= n; dice++) {
            //Arrays.fill(dp[dice], -1);
            for (int tar = 0; tar <= target; tar++) {
                dp[dice][tar] = -1;
            }
        }

        return helper(n, k, target, dp);
    }
}