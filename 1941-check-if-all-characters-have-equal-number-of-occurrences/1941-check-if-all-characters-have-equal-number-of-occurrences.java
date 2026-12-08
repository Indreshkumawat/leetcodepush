class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> mp = new HashMap<>();

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }

        int val = -1;
        for(Map.Entry<Character,Integer> m : mp.entrySet()){
            if(val == -1){
                val = m.getValue();
            }else if(val != m.getValue()){
                return false;
            }
        }
        return true;
    }
}