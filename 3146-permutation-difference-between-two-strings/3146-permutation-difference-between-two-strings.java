class Solution {
    public int findPermutationDifference(String s, String t) {
        HashMap<Character,Integer> mp = new HashMap<>();

        for(int i = 0;i<s.length();i++){
            mp.put(s.charAt(i),i);
        }

        int sum = 0;

        for(int i = 0;i<t.length();i++){
            char ch = t.charAt(i);
            if(mp.containsKey(ch)){
                sum += Math.abs(mp.get(ch) - i);
            }
        }

        return sum;
    }
}