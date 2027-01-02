class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int c: hand) map.merge(c, 1, Integer:: sum);
        while(!map.isEmpty()){
            int first = map.firstKey();
            for(int c = first; c<first+groupSize; c++){
                if(!map.containsKey(c)) return false;
                map.merge(c, -1, Integer:: sum);
                if(map.get(c) == 0) map.remove(c);
            }
        }
        return true;
    }
}