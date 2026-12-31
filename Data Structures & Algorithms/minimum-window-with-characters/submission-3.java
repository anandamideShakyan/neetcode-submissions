class Solution {
    public String minWindow(String s, String t) {
        if( t.isEmpty()) return "";
        HashMap<Character, Integer> countT = new HashMap<>();
        HashMap<Character, Integer> windowS = new HashMap<>();

        for(char c: t.toCharArray()) {
            countT.put(c, countT.getOrDefault(c, 0)+1);
        }

        int res[]={-1,-1};
        int resLen=Integer.MAX_VALUE;
        int need=countT.size();
        int l=0,r=0,have=0;
        for(r=0;r<s.length();r++){
            char c=s.charAt(r);
            windowS.put(c, windowS.getOrDefault(c, 0) +1);
            if(countT.containsKey(c) && windowS.get(c).equals(countT.get(c))) have++;

            while(have==need) {
                if((r-l+1)<resLen) {
                    resLen=r-l+1;
                    res[0]=l;
                    res[1]=r;
                }
                char temp=s.charAt(l);
                windowS.put(temp, windowS.get(temp)-1);
                if(countT.containsKey(temp) && countT.get(temp)>windowS.get(temp)) {
                    have--;
                }

                l++;
            }
        }
        System.out.println(res[0] + " " + res[1]);

        return resLen == Integer.MAX_VALUE ? "": s.substring(res[0],res[1]+1);
    }
}
