class Solution {
    public String originalDigits(String s) {
        int freq[] = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int ans[] = new int[10];

        if (freq['z' - 'a'] != 0) {
            int count = freq['z' - 'a'];
            ans[0] = count;
            freq['z' - 'a'] = 0;
            freq['e' - 'a'] -= count;
            freq['r' - 'a'] -= count;
            freq['o' - 'a'] -= count;
        }
        if (freq['w' - 'a'] != 0) {
            int count = freq['w' - 'a'];
            ans[2] = count;
            freq['w' - 'a'] = 0;
            freq['t' - 'a'] -= count;
            freq['o' - 'a'] -= count;
        }
        if (freq['u' - 'a'] != 0) {
            int count = freq['u' - 'a'];
            ans[4] = count;
            freq['u' - 'a'] = 0;
            freq['f' - 'a'] -= count;
            freq['r' - 'a'] -= count;
            freq['o' - 'a'] -= count;
        }
        if (freq['x' - 'a'] != 0) {
            int count = freq['x' - 'a'];
            ans[6] = count;
            freq['x' - 'a'] = 0;
            freq['s' - 'a'] -= count;
            freq['i' - 'a'] -= count;
        }
        if (freq['g' - 'a'] != 0) {
            int count = freq['g' - 'a'];
            ans[8] = count;
            freq['g' - 'a'] = 0;
            freq['e' - 'a'] -= count;
            freq['i' - 'a'] -= count;
            freq['h' - 'a'] -= count;
            freq['t' - 'a'] -= count;
        }

        // Digit 3 - three
        if (freq['h' - 'a'] != 0) {
            int count = freq['h' - 'a'];
            ans[3] = count;

            freq['t' - 'a'] -= count;
            freq['h' - 'a'] -= count;
            freq['r' - 'a'] -= count;
            freq['e' - 'a'] -= 2 * count;
        }

        // Digit 5 - five
        if (freq['f' - 'a'] != 0) {
            int count = freq['f' - 'a'];
            ans[5] = count;

            freq['f' - 'a'] -= count;
            freq['i' - 'a'] -= count;
            freq['v' - 'a'] -= count;
            freq['e' - 'a'] -= count;
        }

        // Digit 7 - seven
        if (freq['s' - 'a'] != 0) {
            int count = freq['s' - 'a'];
            ans[7] = count;

            freq['s' - 'a'] -= count;
            freq['e' - 'a'] -= 2 * count;
            freq['v' - 'a'] -= count;
            freq['n' - 'a'] -= count;
        }

        // Digit 1 - one
        if (freq['o' - 'a'] != 0) {
            int count = freq['o' - 'a'];
            ans[1] = count;

            freq['o' - 'a'] -= count;
            freq['n' - 'a'] -= count;
            freq['e' - 'a'] -= count;
        }

        // Digit 9 - nine
        if (freq['i' - 'a'] != 0) {
            int count = freq['i' - 'a'];
            ans[9] = count;

            freq['n' - 'a'] -= 2 * count;
            freq['i' - 'a'] -= count;
            freq['e' - 'a'] -= count;
        }
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < 10; i++) {
            while (ans[i] > 0) {
                result.append(i);
                ans[i]--;
            }
        }

        return result.toString();

    }
}