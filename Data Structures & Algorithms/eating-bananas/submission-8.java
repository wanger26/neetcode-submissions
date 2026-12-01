class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxBananas = 0;
        for(int pile : piles) {
            maxBananas = Math.max(maxBananas, pile);
        }

        int left = 1;
        int right = maxBananas;

        int result = 0;
        while(left <= right) {
            
            int rate = (left + right)/2;

            long totalTime = 0;
            for(int pile : piles) {
                totalTime += (long) pile / rate + (pile % rate == 0 ? 0 : 1);
            }

            if(totalTime <= h) {
                result = rate;
                right = rate - 1;
            } else {
                left = rate + 1;
            }
        }
        
        return result;
    }
}
