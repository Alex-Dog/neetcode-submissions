class Solution {
    public int maxProfit(int[] prices) {
        int bestProf = 0;
        int leftPtr = 0;
        int rightPtr = 1;

        while (rightPtr < prices.length) {
            if (prices[rightPtr] < prices[leftPtr]) {
                leftPtr = rightPtr;
            } else {
                bestProf = Math.max(prices[rightPtr] - prices[leftPtr], bestProf);
            }
            rightPtr++;
        }
        return bestProf;

    }
}
