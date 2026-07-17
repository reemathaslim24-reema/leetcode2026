class Solution {
    public int maxDistance(int[] position, int m) {
       Arrays.sort(position);
       int left=1;
       int r=position[position.length-1]-position[0];
       int ans=0;
       while(left<=r){
        int mid=left+(r-left)/2;
        if(canPlace(position,m,mid)){
            ans=mid;
            left=mid+1;
        }
        else{
            r=mid-1;
        }
       }
       return ans;
        
    }
    public boolean canPlace(int[] position, int m, int mid) {
        int balls=1;
        int last=position[0];

        for(int i=1;i<position.length;i++){
            if(position[i]-last>=mid){
                balls++;
                last=position[i];
            }
        }
        return balls>=m;
    }

}