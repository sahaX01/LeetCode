class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];

        char arr[] = s.toCharArray();
        
        for(char ch : arr){
            freq[ch-'a']++;
        }

        int totalDistinct = 0;

        for(int x : freq){
            if(x != 0){
                totalDistinct++;
            }
        }

        if(totalDistinct <= k) return 0;
        Arrays.sort(freq);
        int ans = 0;
        int remove = totalDistinct - k;

        int i=0;
        while(remove > 0){
            if(freq[i] > 0){
                ans += freq[i];
                remove--;
            }
            i++;
        }

        return ans;
    }
}