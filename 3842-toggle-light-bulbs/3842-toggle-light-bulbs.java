class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        //HashMap<Integer,Boolean> mp = new HashMap<>();
        boolean check[] = new boolean[101];

        for(int x : bulbs){
            if(check[x]){
                check[x] = false;
            }else{
                check[x] = true;
            }
        } 

        List<Integer> ans = new ArrayList<>();
        
        for(int i = 0;i<check.length;i++){
            if(check[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}