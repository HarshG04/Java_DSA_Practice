package Arrays;

public class Best_Time_to_Buy_and_Sell_Stock_121 {
    class Solution {
        public int maxProfit(int[] prices) {
            int maxProfit = 0;
            int buyPrice = prices[0];
            for(int i=1;i<prices.length;i++){
                if(prices[i]<buyPrice) buyPrice = prices[i];
                else{
                    maxProfit = Math.max(maxProfit,prices[i]-buyPrice);
                }
            }
            return maxProfit;

        }
    }

/*
    approach to solve:
        we will buy the stock at curr price and in future
        if we found stock lesser than that we will buy that
        else if we compare the profit with our maxProfit and update the maxProfit
*/
}
