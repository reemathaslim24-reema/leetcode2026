class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int p1=0;
        int p2=0;
        int n1=nums1.length;
        int n2=nums2.length;
        int mid=(n1+n2+1)/2;
        int[] res=new int[n1+n2];
        int i=0;
        while(p1<n1 && p2<n2){
            if(nums1[p1]<nums2[p2]){
                res[i++]=nums1[p1++];
            }
            else{
                res[i++]=nums2[p2++];
                // p2++;
            }
            // i++;
        }
        while(p1<n1){
            // if(nums1[p1]<nums2[p2]){
                res[i++]=nums1[p1++];
           
            // i++;
        }
        while(p2<n2){
            // if(nums1[p1]<nums2[p2]){
                res[i++]=nums2[p2++];
           
            // i++;
        }
       
        if((n1+n2)%2==0){
            return (double) (res[mid-1]+res[mid])/2.0;
        }
        else{
            return (double) res[mid-1]/1.0;
        }
        
    }
}