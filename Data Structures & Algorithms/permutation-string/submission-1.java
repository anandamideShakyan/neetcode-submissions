class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int count1[] = new int[26];
        
        for(int i=0;i<s1.length();i++) {
            count1[s1.charAt(i)-'a']++;
        }
        int need = 0;
        for(int i=0;i<26;i++){
            if(count1[i]!=0) need++;
        }
        for(int i=0;i<s2.length();i++) {
            int curr=0;
            int count2[] = new int[26];
            for(int j=i;j<s2.length();j++){
                count2[s2.charAt(j)-'a']++;
                if(count2[s2.charAt(j)-'a'] == count1[s2.charAt(j)-'a']) curr++;
                else if( count2[s2.charAt(j)-'a']> count1[s2.charAt(j)-'a']) {
                    break; 
                }
                if(curr==need) return true;
            }
        }
        return false;
    }
}
