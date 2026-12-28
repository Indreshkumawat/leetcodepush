class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int arr[] = new int[n+1];

        for(int i = 0;i<n;i++){
           int v = lights[i];
            if (v > 0) {

                int L = Math.max(0, i - v);
                int R = Math.min(n - 1, i + v);

                arr[L]++;
                arr[R + 1]--;
            }
        }

         int[] coverage = new int[n];

        int sum = 0;

        for (int i = 0; i < n; i++) {

            sum += arr[i];

            coverage[i] = sum;
        }


        int ans = 0;
        int cnt = 0;

        for (int i = 0; i < n; i++) {

            if (coverage[i] == 0) {

                cnt++;

            } else {
                ans += (cnt + 2) / 3;

                cnt = 0;
            }
        }

        ans += (cnt + 2) / 3;

        return ans;
    }
}