public class BuyAndSellStock {

    /*
     *  You are given an array prices where prices[i] is the price of a given stock on the ith day.
     *  You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
     *  Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
     * */
    public int maxProfit(int[] prices) {
        int minBuyingPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            maxProfit = Math.max(maxProfit, prices[i] - minBuyingPrice);
            minBuyingPrice = Math.min(minBuyingPrice, prices[i]);
        }

        return maxProfit;
    }

    public int maxProfitBruteForce(int[] prices) {
        int max = 0, min = Integer.MAX_VALUE;
        for (int price : prices) {
            max = Math.max(max, price - min);
            min = Math.min(min, price);
        }
        return max;
    }

    /* *
     *  Variant question: Buy and Sell Stock II
     * you are given two arrays departure and arrival, where departure[i] is the time of
     *  departure of the ith flight and arrival[i] is the time of arrival of the ith flight.
     *  you want to minimize your cost by choosing a single day to buy a departure ticket
     *  and choosing a different day in the future to buy an arrival ticket.
     *
     *  Return the maximum profit you can achieve from a single round trip flight.
     * */

    public int maxProfitVariant(int[] departure, int[] arrival) {
        int minDepartureCost = departure[0];
        int minCost = Integer.MAX_VALUE;
        for (int i = 1; i < departure.length; i++) {
            minCost = Math.min(minCost, arrival[i] + minDepartureCost);
            minDepartureCost = Math.min(minDepartureCost, departure[i]);
        }
        return minCost;
    }


    public static void main(String[] args) {
        BuyAndSellStock stock = new BuyAndSellStock();
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum Profit: " + stock.maxProfit(prices)); // Output: 5
        // Example with no profit
        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("Maximum Profit: " + stock.maxProfit(prices2)); // Output: 0

        // Example with single element
        System.out.println("Maximum Profit (Single Element): " + stock.maxProfitBruteForce(prices)); // Output: 0

        int[] departure = {1, 2, 3, 4};
        int[] arrival = {4, 3, 2, 1};
        System.out.println("Maximum Profit Variant: " + stock.maxProfitVariant(departure, arrival)); // Output: 2


    }
}
