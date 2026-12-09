class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        int currsum =0;
        HashMap<Integer,Integer> hm = new HashMap<>();
        hm.put(0,1);
        for(int i =0;i<n;i++){
            currsum += nums[i];
            int reqsum = currsum -k;
            if(hm.containsKey(reqsum)){
                count += hm.get(reqsum);
            }
            if(hm.containsKey(currsum)){
                hm.put(currsum,hm.get(currsum)+1);
            }
            else{
                hm.put(currsum,1);
            }
        }return count;
    }
}