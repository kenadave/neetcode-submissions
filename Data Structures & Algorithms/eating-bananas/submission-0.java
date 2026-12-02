class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int ans=0;
        int left=1;
        int right=0;
        for(int pile:piles){
            right=Math.max(right,pile);
        }
        ans=right;
        while(left<=right){
            int mid = left + (right - left)/2;
            long hoursNeeded=0;
            for(int pile:piles){
                hoursNeeded += (long) (pile + mid - 1)/mid;
            }
            if(hoursNeeded<=h){
                ans = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return ans;
    }
}
