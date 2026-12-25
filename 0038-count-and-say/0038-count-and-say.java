class Solution {
    public String countAndSay(int n) {
        if(n == 1) return "1";
        String s = countAndSay(n-1);
        int len = 1;
        String newstr = "";
        for(int i=0; i<s.length()-1; i++){
            if(s.charAt(i) == s.charAt(i+1)){
                len++;
            }else{
                newstr += len;
                newstr += s.charAt(i);
                len = 1;
            }
        }

        newstr += len;
        newstr += s.charAt(s.length()-1);
        return newstr;
    }
}