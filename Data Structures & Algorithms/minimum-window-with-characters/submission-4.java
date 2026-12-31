class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty()) return "";
        HashMap<Character, Integer> countT = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();
        int res[] = {-1,-1};
        int resLen = Integer.MAX_VALUE;

        for(char c: t.toCharArray()){
            countT.put(c, countT.getOrDefault(c, 0)+1);
        }
        int need = countT.size();
        int l=0, have=0;
        int len=s.length();

        for(int r=0;r<len;r++) {
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c,0)+1);
            if( countT.containsKey(c) && countT.get(c).equals(window.get(c))) have++;

            while(have==need) {
                char leftE=s.charAt(l);
                if((r-l+1)<resLen) {
                    resLen= r-l+1;
                    res[0]= l;
                    res[1]=r;
                }
                window.put(leftE, window.get(leftE)-1);
                if(countT.containsKey(leftE) && countT.get(leftE) > window.get(leftE)) have--;

                l++;
            }
        }
        return resLen == Integer.MAX_VALUE ? "": s.substring(res[0],res[1]+1);
    }
}
