class Solution {
    public int longestPalindrome(String s) {
        int[] alpha = new int[26];
        int[] alpha2 = new int[26];
        int c = 0;
        boolean f = true;
        for(int i = 0 ; i < s.length() ; i++) {
            if(s.charAt(i) >='a' && s.charAt(i) <= 'z') alpha[s.charAt(i) - 'a']++;
            if(s.charAt(i) >='A' && s.charAt(i) <= 'Z') alpha2[s.charAt(i) - 'A'] ++;
        }

        for(int i=0 ; i<26; i++) {
            if(alpha[i] % 2 == 0 ) {
                c+=alpha[i];
            }else{
                c+= alpha[i] - 1;
                if(f) {
                    f = false;
                    c++;
                }
            }

            if(alpha2[i] % 2 == 0 ) {
                c+=alpha2[i];
            }else{
                c+= alpha2[i] - 1;
                if(f) {
                    f = false;
                    c++;
                }
            }
        }
        return c;
    }
}