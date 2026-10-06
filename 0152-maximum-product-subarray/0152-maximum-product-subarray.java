class Solution {
    public int maxProduct(int[] nums) {
        int maxProduct=nums[0];
        int minProduct=nums[0];
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            int current=nums[i];
            int a=current;
            int b=maxProduct*current;
            int c=minProduct*current;

            maxProduct=Math.max(a,Math.max(b,c));
            minProduct=Math.min(a,Math.min(b,c));
 if(maxProduct>max){
            max=maxProduct;
        }
        }
       
        return max;
    }
}