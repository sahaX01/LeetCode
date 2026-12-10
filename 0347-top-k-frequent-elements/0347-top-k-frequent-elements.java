class Solution {
    class Pair implements Comparable<Pair>{
        int v;
        int f;
        Pair(int v, int f){
            this.v = v;
            this.f = f;
        }
        @Override
        public int compareTo(Pair p2){
            return p2.f - this.f;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int x : nums){
            map.put(x, map.getOrDefault(x, 0)+1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(Integer key : map.keySet()){
           pq.add(new Pair(key, map.get(key)));
        }

        int ans[] = new int[k];
        for(int i=0; i<k; i++){
            ans[i] = pq.poll().v;
        }

        return ans;
    }
}