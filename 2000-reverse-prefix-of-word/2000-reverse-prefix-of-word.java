class Solution {
    public String reversePrefix(String word, char ch) {
        char []str = word.toCharArray();
        for(int i = 0;i < word.length();i++){
            if(str[i] == ch){
                int j = 0;
                int k = i;
                while(j < k){
                    char temp = str[j];
                    str[j] = str[k];
                    str[k] = temp; 
                    k--;
                    j++;
                }
                break;
            }
        }
        return new String(str);
    }
}