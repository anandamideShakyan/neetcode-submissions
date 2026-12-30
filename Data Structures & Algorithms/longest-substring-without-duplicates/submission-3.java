class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len=s.length();
        if(len==0) return 0;
        int res=1;
        int l=0,r=l;
        HashMap<Character,Integer> hm=new HashMap<>();
        while(l<=r & r<len){
            if(hm.containsKey(s.charAt(r))){
                l=Math.max(hm.get(s.charAt(r))+1,l);
            }
            hm.put(s.charAt(r),r);
            res=Math.max(res,r-l+1);
            r++;
            
        }
        return res;
     }
}
