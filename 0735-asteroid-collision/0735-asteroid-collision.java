class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        // List<Integer> l = new ArrayList<>();
        // for(int x: asteroids) {
        //     l.add(x);
        // }

        // boolean f = true;
        // while(f) {
        //     f = false;
        //     for(int i=0;i<l.size()-1;i++) {
        //         int a = l.get(i),b =l.get(i+1);

        //         if(a>0 && b<0) {
        //             f=true;

        //             if(a == -b) {
        //                 l.remove(i+1);
        //                 l.remove(i);
        //             }else if(a < -b) {
        //                 l.remove(i);
        //             }else {
        //                 l.remove(i+1);
        //             }
        //         }
        //     }
        // }
        // int[] res = new int[l.size()];
        // for(int i=0; i<l.size(); i++) {
        //     res[i] = l.get(i);
        // }
        // return res;

        Stack<Integer> st = new Stack<>();

        for(int x: asteroids) {
            boolean f = true;

            while(!st.isEmpty() && st.peek() > 0 && x < 0) {
                if(st.peek() < -x) {
                    st.pop();
                }else if(st.peek() == -x) {
                    st.pop();
                    f=false;
                    break;
                }else {
                    f = false;
                    break;
                }
            }

            if(f) st.push(x);
        }
        int[] res = new int[st.size()];
        for(int i=0;i<res.length;i++) {
            res[i] = st.get(i);
        }
        return res;
    }
}