class Solution {
    public double minimumAverage(int[] nums) {
        List<Integer> l = new ArrayList<>();
        List<Double> res = new ArrayList<>();

        for(int x: nums) {
            l.add(x);
        }

        int min, max;

        while(!l.isEmpty()) {
            min = Integer.MAX_VALUE; max = Integer.MIN_VALUE;

            for(int x: l) {
                min = Math.min(min, x);
                max = Math.max(max, x);
            }

            res.add((min + max) / 2.0);
            l.remove(Integer.valueOf(min));
            l.remove(Integer.valueOf(max));
        }
        
        double ans = Double.MAX_VALUE;
        for(double x: res) {
            ans = Math.min(x, ans);
        }

        return ans;
    }
}