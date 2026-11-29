class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
          int digit = num.charAt(i) - '0';
          while(k>0 && !st.isEmpty() && digit < st.peek()){
           st.pop();
           k--;
          }
          
          st.push(digit);
        }
        
        // in case "123456" , k=3
        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        if(st.isEmpty()){
            return "0";
        }
        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        
        sb.reverse();

        while(sb.length() > 0 && sb.charAt(0) == '0'){
            sb.deleteCharAt(0);
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }
}