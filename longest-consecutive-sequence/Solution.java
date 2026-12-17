class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0)
            return 0;
        int n = nums.length;
        int max = 0;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int cnt = 1;
                int current = num;
                while (set.contains(current + 1)) {
                    cnt++;
                    current++;
                }
                max = Math.max(max, cnt);
            }
        }
        return max;
    }
}