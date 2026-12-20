class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int count = 0;
        int currsum = 0;
        hm.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
            currsum += nums[i];
            int sum = currsum -k;
            if (hm.containsKey(sum)) {
                count += hm.get(sum);
            }
            if (hm.containsKey(currsum)) {
                hm.put(currsum, hm.get(currsum) + 1);
            } else {
                hm.put(currsum, 1);
            }

        }
        return count;
    }
}