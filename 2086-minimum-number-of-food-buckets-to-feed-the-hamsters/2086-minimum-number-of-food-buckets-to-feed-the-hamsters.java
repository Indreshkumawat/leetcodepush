class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int bucket[] = new int[n];
        int count = 0;
        if(n == 1 && hamsters.charAt(0) == 'H'){
            return -1;
        }

        for(int i = 0;i<n;i++){
            char ch = hamsters.charAt(i);
            if(ch == 'H'){
                if(i > 0 && bucket[i-1] == 1){
                    continue;
                }
                if(i < n-1 && hamsters.charAt(i+1) == '.'){
                    count++;
                    bucket[i+1] = 1;
                }else if(i > 0 && hamsters.charAt(i-1) == '.'){
                    count++;
                    bucket[i-1] = 1;
                }else {
                    return -1;
                }
            }
        }

        return count;
    }
}