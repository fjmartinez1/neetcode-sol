class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];
        for (int i = 1; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        if (piles.length == h) {
            return max;
        }
        
        int left = 1;
        int right = max;
        int res = max;
    
        while (left <= right) {
            int k = left + (right - left) / 2;

            long hours = 0;
            for (int i = 0; i < piles.length; i++) {
                hours += (int) Math.ceil((double) piles[i] / k);

                if (hours > h) {
                    break;
                }
            }

            if (hours > h) {
                left = k + 1;
            } else {
                res = k;
                right = k - 1;
            }
        }

        return res;
    }
}
