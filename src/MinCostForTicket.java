public class MinCostForTicket {

    public static int minCostTickets(int[] days, int[] costs) {
        int maxDay = days[days.length - 1];
        boolean[] travelDay = new boolean[maxDay + 1];

        for (int day : days) {
            travelDay[day] = true;
        }

        int[] dp = new int[maxDay + 1];
        dp[0] = 0; // No cost for day 0
        for (int i = 1; i <= maxDay; i++) {
            if (!travelDay[i]) {
                dp[i] = dp[i - 1]; // No travel on this day, cost remains the same
                continue;
            }
            int oneDayPass = dp[Math.max(0, i - 1)] + costs[0];
            int sevenDayPass = dp[Math.max(0, i - 7)] + costs[1];
            int thirtyDayPass = dp[Math.max(0, i - 30)] + costs[2];
            dp[i] = Math.min(oneDayPass, Math.min(sevenDayPass, thirtyDayPass));
        }
        return dp[maxDay];
    }


    public static void main(String[] args) {
        int[] days = {1, 4, 6, 7, 8, 20};
        int[] costs = {2, 7, 15};

        System.out.println("Minimum cost for tickets: " + minCostTickets(days, costs)); // Output: 11

        int[] days2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 30, 31};
        int[] costs2 = {2, 7, 15};
        System.out.println("Minimum cost for tickets: " + minCostTickets(days2, costs2)); // Output: 17
    }
}
