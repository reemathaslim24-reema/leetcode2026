class Solution {

    public int lowerBound(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int ans = nums.length;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] >= target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public int upperBound(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int ans = nums.length;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] > target) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return ans;
    }

    public int[] searchRange(int[] nums, int target) {

        int lower = lowerBound(nums, target);

        if (lower == nums.length || nums[lower] != target) {
            return new int[]{-1, -1};
        }

        int upper = upperBound(nums, target);

        return new int[]{lower, upper - 1};
    }
}