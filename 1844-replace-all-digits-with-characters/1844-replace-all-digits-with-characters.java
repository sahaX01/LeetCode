class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char arr[] = new char[n];
        for(int i=0; i<n; i++){
            if(i % 2 == 0){
                arr[i] = s.charAt(i);
            }else{
                char ch = arr[i-1];
                char newChar =(char) (ch + (s.charAt(i) - '0'));
                arr[i] = newChar;
            }
        }

        return new String(arr);
    }
}