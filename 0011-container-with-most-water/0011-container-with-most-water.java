class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int maxval=0;
        while(left<right){
            int width=right-left;
            int minheight=Math.min(height[left],height[right]);
            int area=width*minheight;
            maxval=Math.max(area,maxval);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }

        }
        return maxval;
    }
}