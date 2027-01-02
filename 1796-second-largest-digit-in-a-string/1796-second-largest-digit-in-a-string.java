class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondlargest = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
              int num = ch - '0';
              if(num > largest){
                secondlargest = largest;
                largest = num;
              }else if(num > secondlargest && num != largest){
                secondlargest = num;
              }
            }
        }
 
        if(secondlargest != -1) return secondlargest;
        return -1;
    }
}