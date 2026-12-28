class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int offset = 10000;
        int[] count = new int[20001]; // Covers -10000 to 10000
        for (int num : nums) {
            count[num + offset]++;
        }

        int[] result = new int[k];
        for (int pick = 0; pick < k; pick++) {
            int bestIndex = 0;
            for (int i = 1; i < count.length; i++) {
                if (count[i] > count[bestIndex]) {
                    bestIndex = i;
                }
            }
            result[pick] = bestIndex - offset;
            count[bestIndex] = 0; // Cross it out so we don't pick it again
        }
        return result;
    }
}
