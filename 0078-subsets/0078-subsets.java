class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        set(0,ans,nums,new ArrayList<>());
        return ans;
    }

    private void set(int idx,List<List<Integer>> ans,int[] nums,List<Integer> ds){
        ans.add(new ArrayList<>(ds));
        for(int i =idx;i<nums.length;i++){
            if(i != idx && nums[i] == nums[i-1]){
                continue;
            }
            ds.add(nums[i]);
            set(i+1,ans,nums,ds);
            ds.remove(ds.size()-1);
        }
    }
}