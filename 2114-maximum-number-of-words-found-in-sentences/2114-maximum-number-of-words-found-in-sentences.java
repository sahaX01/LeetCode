class Solution {
    public int mostWordsFound(String[] sentences) {
       int max = 0;
       int n = sentences.length;

       for(int i=0; i<n; i++){
        String s = sentences[i];
        int len = s.length();
        int j=0;
        int gap = 0;

        while(j<len){
            if(s.charAt(j) == ' '){
                gap++;
            }
            j++;
        }

        max = Math.max(max, gap+1);
       }

       return max; 
    }
}