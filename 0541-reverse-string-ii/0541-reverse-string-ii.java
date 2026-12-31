class Solution {
    public String reverseStr(String s, int k) {
        char[] ch = s.toCharArray();

        for(int i = 0; i < s.length(); i+= k*2) {
            int st = i, end = Math.min(s.length()-1, i + k -1);

            while(st < end) {
                char temp = ch[st];
                ch[st] = ch[end];
                ch[end] = temp;

                st++;
                end--;
            }
        }

        return new String(ch);
    }
}