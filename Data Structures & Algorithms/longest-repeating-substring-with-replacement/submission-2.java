class Solution {
    public int characterReplacement(String s, int k) {
        // o(m*n) solution
        
        HashSet<Character> hs = new HashSet<>();
        for(char c: s.toCharArray()) hs.add(c);
        int res=0;
        for(char c: hs) {
            int count=0, l=0;
            for(int r=0;r<s.length();r++) {
                if(s.charAt(r)==c) count++;
                // System.out.println(r+" "+l+" "+count);
                while((r-l+1)- count > k){
                    if(s.charAt(l)==c) count--;
                    l++;
                }
                // System.out.println(l);
                res=Math.max(res,r-l+1);
            }
        }
        return res;
    }
}
