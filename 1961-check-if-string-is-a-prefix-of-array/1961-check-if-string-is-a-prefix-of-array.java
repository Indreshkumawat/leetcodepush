class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for(String str : words){
           for(char ch : str.toCharArray()){
             if (i >= s.length()) {
                return false;
            }

            if (ch != s.charAt(i)) {
                return false;
            }

            i++;
           }
           if (i == s.length()) {
            return true;
        }
        }
        return false;
    }
}