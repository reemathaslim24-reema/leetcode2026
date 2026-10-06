class Solution {
    public int maxAbsoluteSum(int[] nums) {
        
        int tot=0;
        int current=0;
        int max=0;
        int currentmin=0;
        int min=0;
        for(int i=0;i<nums.length;i++){
            tot+=nums[i];

            current=Math.max(nums[i],current+nums[i]);
            max=Math.max(max,current);

            currentmin=Math.min(nums[i],currentmin+nums[i]);
            min=Math.min(min,currentmin);

        }
        return Math.max(max,Math.abs(min));
    }
}