class Solution {
    public int maxProfit(int[] prices) {
        int res=0,maxEl=0;
        for(int i=prices.length-1;i>0;i--){
            maxEl=Math.max(maxEl,prices[i]);
            res=Math.max(res,maxEl-prices[i-1]);

        }
        return res;
        
    }
}
