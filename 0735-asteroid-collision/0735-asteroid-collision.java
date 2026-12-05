class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        List<Integer> l = new ArrayList<>();
        for(int x: asteroids) {
            l.add(x);
        }

        boolean f = true;
        while(f) {
            f = false;
            for(int i=0;i<l.size()-1;i++) {
                int a = l.get(i),b =l.get(i+1);

                if(a>0 && b<0) {
                    f=true;

                    if(a == -b) {
                        l.remove(i+1);
                        l.remove(i);
                    }else if(a < -b) {
                        l.remove(i);
                    }else {
                        l.remove(i+1);
                    }
                }
            }
        }
        int[] res = new int[l.size()];
        for(int i=0; i<l.size(); i++) {
            res[i] = l.get(i);
        }
        return res;
    }
}