class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();
        
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }else{
                char prev = st.peek();
                int diff = Math.abs(prev - ch);
                if(diff == 1 || diff == 25){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }
        }
        
        if(st.isEmpty()) return "";
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}