class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();

        for(String x: arr) {
            map.put(x, map.getOrDefault(x,0) +1);
        }

        for(String x: arr) {
            if(map.get(x) == 1) {
                k--;

                if(k == 0 ) {
                    return x;
                }
            }
        }
        return "";
    }
}