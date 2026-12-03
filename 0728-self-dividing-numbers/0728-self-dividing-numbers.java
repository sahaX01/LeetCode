class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList<>();

        for(int i=left; i<=right; i++){
            int num = i;
            boolean flag = true;
            int temp = num;
            while(num > 0){
                int rem = num % 10;
                if(rem == 0){
                    flag = false;
                    break;
                }
                num = num / 10;
                if(temp % rem != 0){
                    flag = false;
                    break;
                }
            }
            if(flag){
                ans.add(temp);
            }
        }
        return ans;
    }
}