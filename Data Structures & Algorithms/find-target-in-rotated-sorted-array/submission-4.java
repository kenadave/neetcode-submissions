class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length-1;
        int ans  = -1;
        int pivot = 0;
        int pivotIndex = 0;
        if(nums.length==1){
            if(nums[0]==target){
                return 0;
            }else{
                return -1;
            }
        }
        while(left < right){
            int mid = left + (right-left)/2;
            if(nums[mid]>nums[right]){
                left = mid + 1;
            }else{
                right = mid;
            }
        }
        
        pivot = right;
        pivotIndex = pivot;
        System.out.println("pivot"+pivot);
        left = 0;
        right = nums.length-1;
        //search in left subarray
        while(left <= pivot){
            int mid = left + (pivot - left)/2;
            if(nums[mid] > target){
                pivot = mid - 1;
            }else if(nums[mid] < target){
                left = mid + 1;
            }else{
                return mid;
            }
        }
        left = 0;
        pivot = pivotIndex;
        right = nums.length-1;
        //search in right subarray
        while(pivot <= right){
            int mid = pivot + (right - pivot)/2;
            if(nums[mid] > target){
                right = mid - 1;
            }else if(nums[mid] < target){
                pivot = mid + 1;
            }else{
                return mid;
            }
        }
        return ans;
    }
}
