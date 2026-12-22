class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int count = 0;

        for(char ch : s.toCharArray()){
            if(freq[ch-'a'] == 0){
                count++;
            }
            freq[ch - 'a']++;
        }

        int d = count - k;

        if(d <= 0)
           return 0;

        Arrays.sort(freq);

        int ans = 0;

        for(int i : freq){
            if(i != 0){
                d--;
                ans += i;
            }
            if(d <= 0){
                break;
            }
        }

        return ans;
    }
}