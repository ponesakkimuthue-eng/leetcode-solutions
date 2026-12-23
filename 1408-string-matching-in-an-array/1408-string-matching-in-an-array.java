class Solution {
    public List<String> stringMatching(String[] words) {
        List<String> l=new ArrayList<>();
        int n=words.length;
        for(int i=0;i<n;i++){
            String s=words[i];
            for(int j=0;j<n;j++){
                String ss=words[j];
                if(i!=j && s.contains(ss)){
                    if(!l.contains(ss)){
                        l.add(ss);
                    }
                }
            }
        }
        return l;
    }
}