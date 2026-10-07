class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] result = new int[n];

        // LEFT PRODUCT
        int prefix = 1;

        for (int i = 0; i < n; i++) {
            left[i] = prefix;
            prefix = prefix * nums[i];
        }

        // RIGHT PRODUCT
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            right[i] = suffix;
            suffix = suffix * nums[i];
        }

        // LEFT × RIGHT
        for (int i = 0; i < n; i++) {
            result[i] = left[i] * right[i];
        }

        return result;
    }
}