class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l=new ArrayList<>();
        Map<Integer,Integer> m=new HashMap<>();
        for(int i:bulbs){
            m.put(i,m.getOrDefault(i,0)+1);
        }
        for(int i:m.keySet()){
            int j=m.get(i);
            if(j%2==1){
                l.add(i);
            }
        }
        Collections.sort(l);
        return l;
    }
}