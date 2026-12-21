class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int preProd = 1;
        int sufProd = 1;
        int maxprod = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (preProd == 0)
                preProd = 1;
            if (sufProd == 0)
                sufProd = 1;

            preProd *= nums[i];
            sufProd *= nums[n - i - 1]; // gets the last index in decresing order
            maxprod = Math.max(maxprod, Math.max(preProd, sufProd));
        }
        return maxprod;
    }
}