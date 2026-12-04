class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int copy[] = arr.clone();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int x : arr){
            pq.add(x);
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        
        int k = 1;
        while(!pq.isEmpty()){
            int value = pq.remove();
            if(!map.containsKey(value)){
                map.put(value, k++);
            }
        }

        int ans[] = new int[arr.length];
        for(int i=0; i<arr.length; i++){
            ans[i] = map.get(arr[i]);
        }

        return ans;
    }
}