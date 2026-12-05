class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(int i = 0;i<s.length();i++){
            char ch  = s.charAt(i);

            if(!st.empty()){
                char temp = st.peek();
                if((ch == 'a' && temp == 'z') || (ch == 'z' && temp == 'a')){
                    st.pop();
                    continue;
                }
                if(Math.abs(ch - temp) == 1){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }else{
                st.push(ch);
            }
        }  

        StringBuilder ans = new StringBuilder();

        while(!st.empty()){
            ans.append(st.pop());
        } 
        return ans.reverse().toString();     
    }
}