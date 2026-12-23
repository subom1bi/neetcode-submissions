class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> ana1 = new HashMap<>();
        HashMap<Character,Integer> ana2 = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            if(ana1.containsKey(s.charAt(i))){
                ana1.put(s.charAt(i),ana1.get(s.charAt(i))+1);
            }else{
                ana1.put(s.charAt(i), 1);
            }

        }

        for(int i=0; i<t.length(); i++){
            if(ana2.containsKey(t.charAt(i))){
                ana2.put(t.charAt(i),ana2.get(t.charAt(i))+1);
            }else{
                ana2.put(t.charAt(i), 1);
            }
        }

        return(ana1.equals(ana2));
    }
}
