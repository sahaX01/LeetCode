class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        TreeMap<Integer, Boolean> map = new TreeMap<>();
        
        for(int i=0; i<bulbs.size(); i++){
            int key = bulbs.get(i);
            map.put(key, !(map.getOrDefault(key, false)));
        }
        
        List<Integer> ans = new ArrayList<>();

        for(int key : map.keySet()){
            if(map.get(key)){
                ans.add(key);
            }
        }

        return ans;
    }
}