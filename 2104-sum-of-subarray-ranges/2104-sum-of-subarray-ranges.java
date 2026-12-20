
class Solution {

    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] < nums[i])) {

                int mid = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += count * nums[mid];
            }

            if (i < n) st.push(i);
        }

        return sum;
    }

    private long sumMin(int[] nums) {
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || nums[st.peek()] > nums[i])) {

                int mid = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += count * nums[mid];
            }

            if (i < n) st.push(i);
        }

        return sum;
    }
}
