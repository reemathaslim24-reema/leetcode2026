class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int leftMax=height[left];
        int rightMax=height[right];
        int unit=0;
        while(left<right){
            if(leftMax<rightMax){
                left++;
                if(height[left]>leftMax){
                    leftMax=height[left];
                }
                    unit+=leftMax-height[left];
            }
            else{
                right--;
                if(height[right]>rightMax){
                    rightMax=height[right];
                }

                    unit+=rightMax-height[right];

            }
            

        }
        return unit;
        
    }
}