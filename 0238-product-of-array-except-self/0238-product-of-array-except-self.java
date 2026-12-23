class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix = 1;
        int suffix = 1;
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] += suffix;
            suffix *= nums[i];
        }
        for (int j = nums.length - 1; j >= 0; j--) {
            ans[j] = prefix * ans[j];
            prefix *= nums[j];
        }
        return ans;
    }
}