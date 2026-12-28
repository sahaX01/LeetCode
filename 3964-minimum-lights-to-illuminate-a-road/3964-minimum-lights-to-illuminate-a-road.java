class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int diff[] = new int[n];

        // Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                
                diff[left]++;
                if(right+1 < n){
                    diff[right+1]--;
                }
            }
        }

        int bulb = 0;
        int cummSum = 0;
        for (int i = 0; i < n; i++) {
            cummSum += diff[i];

            if(cummSum == 0){
                bulb++;
                cummSum += 1;
                
                int R = Math.min(n-1, i+2);
                if(R+1 < n){
                    diff[R+1]--;
                }
            }
        }

        return bulb;
    }
}