class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        if(nums.length == k){
            return nums;
        }
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
            map.put(nums[i],1);
            }
        }
        List<Integer>[] buc = new List[nums.length + 1];
        for(int keys : map.keySet()){
            int freq = map.get(keys);
            if(buc[freq] == null){
                buc[freq] = new ArrayList<>();
            }
            buc[freq].add(keys);
        }
        int index  = 0;
        int[] res = new int[k];
        for(int i = buc.length-1;i>=0;i--){
            if(buc[i]!=null){
                for(int j=0;j<buc[i].size();j++){
                    res[index] = buc[i].get(j);
                    index++;
                    if(index == k){
                        return res;
                    }
                }
            }
        }     
        return res;
    }
}