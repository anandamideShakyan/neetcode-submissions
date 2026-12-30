class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len=s.length();
        if(len==0 || len==1) return len;
        int l=0,r=1;
        int res=1;
        HashSet<Character> hs=new HashSet<>();
        hs.add(s.charAt(l));
        while(l<=r && r<len) {
            if(!hs.contains(s.charAt(r))) {
                res=Math.max(res, r-l+1);
                hs.add(s.charAt(r));
                r++;
            }
            else{
                hs.remove(s.charAt(l));
                l++;
            }
            
        }

        return res;
    }
}
