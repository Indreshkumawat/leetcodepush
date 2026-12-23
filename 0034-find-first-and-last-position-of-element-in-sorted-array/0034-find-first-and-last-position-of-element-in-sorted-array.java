class Solution {
    int findFirst(int[] nums, int target){
        int s = 0;
        int e = nums.length-1;
        int ans = -1;
        while(s <= e){
            int mid = s + (e-s)/2;
            if(nums[mid] == target){
                ans = mid;
                e = mid - 1;
            }
            else if(nums[mid] < target){
                s = mid + 1;
            }else{
                e = mid -1;
            }
        }
        return ans;
    }
     int findLast(int[] nums, int target){
        int s = 0;
        int e = nums.length-1;
        int ans = -1;
        while(s <= e){
            int mid = s + (e-s)/2;
            if(nums[mid] == target){
                ans = mid;
                s = mid + 1;
            }
            else if(nums[mid] < target){
                s = mid + 1;
            }else{
                e = mid -1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {

        int res[] = new int[2];
        res[0] = findFirst(nums,target);
        res[1] = findLast(nums,target);

        return res;
    }
}