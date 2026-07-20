class Solution {
    public int splitArray(int[] nums, int k) {
        int left=0;
        int right=0;
        for(int i=0;i<nums.length;i++){
            left=Math.max(left,nums[i]);
            right+=nums[i];
        }
        int ans=right;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(canSplit(nums,k,mid)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
     public boolean canSplit(int[] nums, int k, int mid) {
        int subarray=1;
        int  currentSum=0;
        for(int i=0;i<nums.length;i++){

        if(currentSum+nums[i]>mid){
            subarray++;
            currentSum=nums[i];
        }
        else{
            currentSum+=nums[i];
        }
     }
    return subarray<=k;
     }
}