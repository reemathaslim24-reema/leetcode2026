class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        
        if((long) m*k >bloomDay.length){
            return -1;
        }
        int left=Integer.MAX_VALUE;
        int right=Integer.MIN_VALUE;

        for(int i=0;i<bloomDay.length;i++){
            left=Math.min(left,bloomDay[i]);
            right=Math.max(right,bloomDay[i]);
        }
        int ans=right;
        
        while(left<=right){
            int mid=left+(right-left)/2;
            int flowers=0;
        int bouquets=0;

        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                flowers++;
            }else{
                flowers=0;
            }
        

            if(flowers==k){
                bouquets++;
                flowers=0;
            }
        }
        if(bouquets>=m){
            ans=mid;
            right=mid-1;
        }
        else{
            left=mid+1;
        }
        }
return ans;
        
    }
}