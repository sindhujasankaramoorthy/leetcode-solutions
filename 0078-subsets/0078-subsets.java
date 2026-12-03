class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        generate(nums,0, new ArrayList<>());
        return ans;
    }

    public void generate(int[] nums, int idx, List<Integer> res) {
        if(idx == nums.length) {
            ans.add(new ArrayList<>(res));
            return;
        }
        res.add(nums[idx]);
        generate(nums, idx+1, res);
        res.remove(res.size()-1);
        generate(nums, idx+1, res);
    }
}