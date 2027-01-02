class Solution {
    public int secondHighest(String s) {
        List<Integer> l=new ArrayList<>();
        Set<Integer> ss=new HashSet<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int cc=c-'0';
                ss.add(cc);
            }
        }
        if(ss.size()==1 || ss.size()==0){
            return -1;
        }
        for(int i:ss){
            l.add(i);
        }
        Collections.sort(l,Collections.reverseOrder());
        return l.get(1);
    }
}