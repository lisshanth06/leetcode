class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int e = numbers.length - 1;
        int s = 0;
        while (l < e) {
            s = numbers[l] + numbers[e];
            if (s == target) {
                return new int[] { l + 1, e + 1 };
            } else if (target > s) {
                l++;
            } else {
                e--;
            }
        }
        return new int[0];
    }
}