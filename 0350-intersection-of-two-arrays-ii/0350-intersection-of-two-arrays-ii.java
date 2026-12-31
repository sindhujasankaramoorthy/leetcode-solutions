class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> res = new ArrayList<>();

        for(int x : nums1) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        for(int x : nums2) {
            if(map.getOrDefault(x, 0) > 0) {
                res.add(x);
                map.put(x, map.get(x) - 1);
            }
        }

        int[] ans = new int[res.size()];

        for(int i = 0; i < res.size(); i++) {
            ans[i] = res.get(i);
        }

        return ans;
    }
}