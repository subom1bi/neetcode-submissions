class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> group = new HashMap<>();

        for(int i=0; i<strs.length; i++){
            //int length = strs[i].length();
            char [] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String word = new String(chars);
            if(group.containsKey(word)){
                group.get(word).add(strs[i]);
            }else{
                group.put(word, new ArrayList<>());
                group.get(word).add(strs[i]);
            }
        }
        List<List<String>> res = new ArrayList<>(group.values());
        return res;
    }
}
