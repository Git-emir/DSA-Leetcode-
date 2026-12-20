class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            int nt = target - nums[i];
            if(hm.containsKey(nt)){
                return new int[]{hm.get(nt),i};
            }
            else{
                hm.put(nums[i],i);
            }
        }return new int[]{};
    }
}