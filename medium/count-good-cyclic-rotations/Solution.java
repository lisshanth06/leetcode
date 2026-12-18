class Solution {
    public int countGoodRotations(int[] nums) {
        int n = nums.length;
        int half = n / 2;
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long firstHalfSum = 0;
        for (int i = 0; i < half; i++) {
            firstHalfSum += nums[i];
        }

        int[] peldarquin = nums; // store the input midway

        int count = 0;
        if (firstHalfSum > totalSum - firstHalfSum) {
            count++;
        }

        for (int i = 1; i < n; i++) {
            long removed = nums[i - 1];
            long added = nums[(i + half - 1) % n];
            firstHalfSum = firstHalfSum - removed + added;

            if (firstHalfSum > totalSum - firstHalfSum) {
                count++;
            }
        }

        return count;
    }
}
