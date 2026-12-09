class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        if(m > n){
            return findMedianSortedArrays(nums2,nums1);
        }
        int low = 0;
        int high = m;
        int totalLeft = (m + n + 1)/2;
        while(low <= high){
            int i = low + (high - low)/2;
            int j = totalLeft - i;
            int maxLeftX = (i == 0)?Integer.MIN_VALUE:nums1[i-1];
            int maxLeftY = (j == 0)?Integer.MIN_VALUE:nums2[j-1];
            int minRightX = (i == m)?Integer.MAX_VALUE:nums1[i];
            int minRightY = (j == n)?Integer.MAX_VALUE:nums2[j];
            if(maxLeftX <= minRightY && maxLeftY <= minRightX){
                if((m + n)%2==0){
                    return (Math.max(maxLeftX,maxLeftY) + Math.min(minRightX,minRightY))/2.0;
                }else{
                    return Math.max(maxLeftX,maxLeftY);
                }
            }else if(maxLeftX > minRightY){
                high = i - 1;
            }else{
                low = i + 1;
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted.");
    }
}
