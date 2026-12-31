class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0) return 0;
        HashSet<Character> hs=new HashSet<>();
        int res=1;
        int l=0;
        for(int r=0;r<s.length();r++) {
            while(hs.contains(s.charAt(r))) { 
                hs.remove(s.charAt(l));
                l++;
            }

            hs.add(s.charAt(r));

            res=Math.max(res, (r-l+1));
        }
        return res;
    }
}
