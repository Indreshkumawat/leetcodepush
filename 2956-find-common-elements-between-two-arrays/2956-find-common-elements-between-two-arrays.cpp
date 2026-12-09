class Solution {
public:
    vector<int> findIntersectionValues(vector<int>& nums1, vector<int>& nums2) {
        set<int> s1;

        for(int x : nums1){
            s1.insert(x);
        }

        set<int> s2;

        for(int x : nums2){
            s2.insert(x);
        }
        int answer1 = 0;

        for(int x : nums1){
            if(s2.find(x) != s2.end()){
                answer1++;
            }
        }

        int answer2 = 0;
         
        for(int x : nums2){
            if(s1.find(x) != s1.end()){
                answer2++;
            }
        }

        return {answer1,answer2};
    }
};