class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        //brute force
        /*int[] res = new int[nums1.length];
        Arrays.fill(res,-1);
        boolean f = false;

        for(int i = 0; i < nums1.length ; i++) {
            for(int j = 0 ; j< nums2.length;j++) {
                if(nums1[i] == nums2[j]) {
                    f=true;
                }
                if(f && nums1[i] < nums2[j]) {
                    res[i]=nums2[j];
                    break;
                }
            }
            f=false;
        }
        return res;*/

        //monotomic stack + map
        Stack<Integer> s = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int x:nums2) {
            while(!s.isEmpty() && s.peek() < x) {
                map.put(s.pop(), x);
            }
            s.push(x);
        }

        while(!s.isEmpty()) {
            map.put(s.pop(), -1);
        }

        int[] res = new int[nums1.length];
        for(int i=0;i<nums1.length; i++) {
            res[i]=map.get(nums1[i]);
        }
        return res;                                                                                                                                                                                       
    }
}