class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer, Integer> count = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            
            int res = target - nums[i];
            if(count.containsKey(res)&& count.get(res)!=i){
                return new int[] {count.get(res), i};
            }
            count.put(nums[i],i);
        }
        return new int[0];
    }
}
