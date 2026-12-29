class Solution {
    public int maxProfit(int[] prices) {
        int min=prices[0];
        int index=0;
        int sold =0;
        int profit=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }
            if(prices[i]>min){
                sold=prices[i];
                if(sold-min>profit){
                    profit=sold-min;
                }
            }
        }
        return profit;
    }
}