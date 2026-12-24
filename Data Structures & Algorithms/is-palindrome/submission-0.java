class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder newstr = new StringBuilder();
        int length = s.length();
        for(int i = 0; i<length; i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                char c = Character.toLowerCase(s.charAt(i));
                newstr.append(c);
            }

        }
        int length2 = newstr.length();
        for(int i = 0; i<length2; i++){
            if(newstr.charAt(i)!= newstr.charAt(length2-1-i)){
                return false;
            }
        }
        return true;
    }
}