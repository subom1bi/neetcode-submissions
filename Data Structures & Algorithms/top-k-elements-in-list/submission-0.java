class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<>();
        for(int i=0; i< nums.length; i++){
            if(count.containsKey(nums[i])){
                count.put(nums[i], count.get(nums[i])+1);
            }else{
                count.put(nums[i],1);
            }
        }
        int[] res = new int[k];
        for(int i=0; i<k; i++){
            int winner = 0;
            int max = 0;
            for( int occ : count.keySet()){
                if(count.get(occ) > max){
                    max = count.get(occ);
                    winner = occ;
                }
            }
            res[i] = winner;
            count.remove(winner);
        }
        return res;
    }
}
