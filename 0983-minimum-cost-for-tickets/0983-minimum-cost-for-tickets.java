class Solution {

    private int linearSearch(int index, int[] days, int searchValue) {

        while (index < days.length) {
            if (days[index] >= searchValue) {
                break;
            }

            ++index;
        }

        return index;
    }

    public int helper(int index, int[] days, int[] costs, int[] dp) {

        if (index == days.length) {
            return 0;
        }
        if (dp[index] != 0) {
            return dp[index];
        }

        int oneDayPass = costs[0] + helper(index + 1, days, costs, dp);

        int searchValue = days[index] + 7;
        int searchIndex = linearSearch(index, days, searchValue);

        int sevenDayPass = costs[1] + helper(searchIndex, days, costs, dp);

        searchValue = days[index] + 30;
        searchIndex = linearSearch(index, days, searchValue);

        int thirtyDayPass = costs[2] + helper(searchIndex, days, costs, dp);

        int minCost = Math.min(oneDayPass, Math.min(sevenDayPass, thirtyDayPass));

        dp[index] = minCost;
        return minCost;
    }

    public int mincostTickets(int[] days, int[] costs) {
        
        int[] dp = new int[days.length];
        return helper(0, days, costs, dp);
    }
}