class Solution {
public:
    vector<int> findIntersectionValues(vector<int>& nums1, vector<int>& nums2) {
        set<int> s1;
        for(int x : nums1){
            s1.insert(x);
        }

        set<int> s2;
        for(int y : nums2){
            s2.insert(y);
        }

        int count1 = 0;

        for(int i = 0;i<nums1.size();i++){
            if(s2.find(nums1[i]) != s2.end()){
                count1++;
            }
        }
        int count2 = 0;
        for(int i = 0;i<nums2.size();i++){
            if(s1.find(nums2[i]) != s1.end()){
                count2++;
            }
        }
        return {count1,count2};
    }
};