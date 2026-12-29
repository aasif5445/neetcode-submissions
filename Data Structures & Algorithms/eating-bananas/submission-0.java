class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;

        for (int pile : piles) {
            if (pile > right) {
                right = pile;
            }
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canFinish(piles, h, mid)) {
                right = mid;     // mid works; try a slower speed
            } else {
                left = mid + 1;  // mid is too slow; need a faster speed
            }
        }

        return left;
    }

    private boolean canFinish(int[] piles, int h, int k) {
        long totalHours = 0;

        for (int pile : piles) {
            totalHours += (pile + k - 1) / k;
            if (totalHours > h) {
                return false;
            }
        }

        return totalHours <= h;
    }
}