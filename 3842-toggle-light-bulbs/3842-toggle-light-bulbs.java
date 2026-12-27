class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>onBulb = new ArrayList<>();

        Map<Integer,Integer>mpp = new TreeMap<>();

        for(int num: bulbs){
            mpp.put(num, mpp.getOrDefault(num, 0)+1);
        }

        for(int num: mpp.keySet()){
            if(mpp.get(num) % 2 != 0){
                onBulb.add(num);
            }
        }

        return onBulb;
    }
}