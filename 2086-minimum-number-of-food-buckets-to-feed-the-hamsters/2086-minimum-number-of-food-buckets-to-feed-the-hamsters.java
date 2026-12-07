class Solution {
    public int minimumBuckets(String hamsters) {
         int n = hamsters.length();
        boolean[] bucket = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (hamsters.charAt(i) == '.') {
                continue;
            }

            // Already fed by a bucket on the left
            if (i > 0 && bucket[i - 1]) {
                continue;
            }

            // Prefer placing bucket on the right
            if (i < n - 1 && hamsters.charAt(i + 1) == '.') {
                bucket[i + 1] = true;
                count++;
            }

            // Otherwise, place it on the left
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                bucket[i - 1] = true;
                count++;
            }

            // Neither side is available
            else {
                return -1;
            }
        }

        return count;
    }
}