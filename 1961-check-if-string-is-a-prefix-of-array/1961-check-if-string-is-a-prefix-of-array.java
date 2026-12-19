class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        String str = new String();

        for(String newStr : words){
            str += newStr;
            if(str.equals(s)){
                return true;
            }
        }

        return false;
    }
}