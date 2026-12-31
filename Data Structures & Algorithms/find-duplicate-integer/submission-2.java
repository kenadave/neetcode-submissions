class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;
        int secondSlow = 0;
        for (int i = 0; i < nums.length; i++) {
            slow = nums[slow];
            fast = nums[nums[fast]];
            if (slow == fast) {
                break;
            }
        }
        for (int j = 0; j < nums.length; j++) {
                    slow = nums[slow];
                    secondSlow = nums[secondSlow];
                    if (slow == secondSlow) {
                        return secondSlow;
                    }
                }
        return 0;
    }
}
