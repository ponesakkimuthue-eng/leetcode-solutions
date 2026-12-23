class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
       Set<Integer> a=new HashSet<>();
       Set<Integer> b=new HashSet<>();
       for(int i:nums1){
        a.add(i);
       }
       for(int i:nums2){
        b.add(i);
       }
       int c1=0;
       int c2=0;
       for(int i:nums1){
        if(b.contains(i)){
            c1++;
        }
       }
       for(int i:nums2){
        if(a.contains(i)){
            c2++;
        }
       }
       return new int[]{c1,c2};
    }
}