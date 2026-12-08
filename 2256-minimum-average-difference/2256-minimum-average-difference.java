class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int i = 0;i<n;i++){
            sum += nums[i]; 
        }
        if(n == 1 || sum == 0){
            return 0;
        }
        long tempSum = 0;
        long minDiff =  Long.MAX_VALUE;
        int index = -1;
        for(int i = 0;i<n;i++){
            tempSum += nums[i];

            long avg1 = tempSum/(i+1);
            long avg2 = 0;
            if(i != n-1){
                avg2 = (sum - tempSum)/(n-i-1);
            }

            long diff = Math.abs(avg1-avg2);

            if(diff < minDiff){
                index = i;
                minDiff = diff;
            }
        }

        return index;
    }
}