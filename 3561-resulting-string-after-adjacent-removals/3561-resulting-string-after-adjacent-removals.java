class Solution {
    public String resultingString(String s) {
        // char[] ch = s.toCharArray();
        // Stack<Character> st = new Stack<>();

        // for(int i = 0 ; i < ch.length; i++) {
        //     if(!st.isEmpty() && (Math.abs(st.peek() - ch[i]) == 1 || Math.abs(st.peek() - ch[i]) == 25)) {
        //         st.pop();
        //     }else {
        //         st.push(ch[i]);
        //     }
        // }

        // StringBuilder res = new StringBuilder();

        // for(char x : st) {
        //     res.append(x);
        // }
        // return res.toString();

        char[] st = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (top >= 0 && (Math.abs(st[top] - curr) == 1 || Math.abs(st[top] - curr) == 25)) {
                top--;
            } else {
                st[++top] = curr;
            }
        }

        return new String(st, 0, top + 1);
    }
}