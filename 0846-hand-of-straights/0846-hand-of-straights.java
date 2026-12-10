class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for(int i=0; i<hand.length; i++){
            map.put(hand[i], map.getOrDefault(hand[i], 0)+1);
        }

        while(!map.isEmpty()){
            int first = map.firstKey();
            for(int i=first; i<first+groupSize; i++){
                if(!map.containsKey(i)){
                  return false;
                }
                map.put(i, map.get(i)-1);
                if(map.get(i) == 0){
                    map.remove(i);
                }
            }
        }

        return true;
    }
}

// 1. Check if hand.length is divisible by groupSize.
// 2. Store card frequencies in TreeMap (sorted order).
// 3. Pick the smallest available card using firstKey().
// 4. Form a consecutive group of groupSize starting from that card.
// 5. Decrease frequency of each used card.
// 6. Remove cards whose frequency becomes 0.
// 7. If any consecutive card is missing, return false.
// 8. If all cards are grouped successfully, return true.