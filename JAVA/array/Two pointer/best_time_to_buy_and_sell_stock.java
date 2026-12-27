
public class best_time_to_buy_and_sell_stock {

    public static int bestTimeToBuyAndSellStock(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            if (minPrice > prices[i]) {
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] arr = { 7, 6, 4, 3, 1};
        System.out.println(bestTimeToBuyAndSellStock(arr));
    }

}
