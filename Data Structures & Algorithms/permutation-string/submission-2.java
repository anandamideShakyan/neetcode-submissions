class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int count1[] = new int[26];
        for(int i=0;i<s1.length();i++){
            count1[s1.charAt(i)-'a']++;
        }
        int need=0;
        for(int i=0;i<26;i++) {
            if(count1[i]!=0) need++;
        }
        for(int i=0;i<s2.length();i++) {
            int cur=0;
            int count2[]= new int[26];

            for(int j=i;j<s2.length();j++) { 
                int idx=s2.charAt(j)-'a';
                count2[idx]++;
                if(count2[idx]==count1[idx]) cur++;
                else if (count2[idx] == count1[idx]+1) break;

                if(cur==need) return true;
            }
        }
        return false;
    }
}
