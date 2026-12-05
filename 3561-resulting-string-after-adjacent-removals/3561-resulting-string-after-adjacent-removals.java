class Solution {
    public String resultingString(String s) {
        char[] ch = s.toCharArray();
        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < ch.length; i++) {
            if(!st.isEmpty() && (Math.abs(st.peek() - ch[i]) == 1 || Math.abs(st.peek() - ch[i]) == 25)) {
                st.pop();
            }else {
                st.push(ch[i]);
            }
        }

        StringBuilder res = new StringBuilder();

        for(char x : st) {
            res.append(x);
        }
        return res.toString();
    }
}