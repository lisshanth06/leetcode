class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        Set<List<Integer>> list = new HashSet<>();
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int val = -(nums[i] + nums[j]);
                List<Integer> lis = new ArrayList<>();
                if (map.containsKey(val) && map.get(val) > j) {       
                    lis.add(val);
                    lis.add(nums[i]);
                    lis.add(nums[j]);
                    Collections.sort(lis);
                    list.add(lis);
                }
            }
        }
        return new ArrayList<>(list);
    }
}