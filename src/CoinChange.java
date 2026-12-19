public class CoinChange {

    private static int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0; // No coins needed for amount 0
        }

        // Create a DP array to store the minimum number of coins for each amount
        int[] dp = new int[amount + 1];
        // Initialize the DP array with a value greater than any possible number of coins
        for (int i = 1; i <= amount; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        dp[0] = 0; // Base case: 0 coins are needed to make amount 0

        // Iterate through each coin
        for (int coin : coins) {
            // Update the DP array for all amounts that can be reached with this coin
            for (int i = coin; i <= amount; i++) {
                if (dp[i - coin] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // If dp[amount] is still Integer.MAX_VALUE, it means it's not possible to form that amount
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }
}
