class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        String arr[] = paragraph.toLowerCase()
                .replaceAll("[^a-z ]", " ")
                .trim()
                .split("\\s+");
        HashMap<String, Integer> map = new HashMap<>();
        HashSet<String> set = new HashSet<>();

        for(String s : arr){
            map.put(s, map.getOrDefault(s, 0)+1);
        }

        for(String s : banned){
            set.add(s);
        }

        int freq = -1;
        String ans = "";
        for(String key : map.keySet()){
          if(!set.contains(key) && map.get(key) > freq){
            ans = key;
            freq = map.get(key);
          }
        }

        return ans;
    }
}