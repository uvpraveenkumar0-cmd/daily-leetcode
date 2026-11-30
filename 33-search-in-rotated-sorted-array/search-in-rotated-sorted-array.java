class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
 
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[low] <= nums[mid]) {
                // Check if target lies within this sorted left half
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1; // Search left
                } else
                 {
                    low = mid + 1;  // Search right
                }
            } 
            else 
            {
                if (nums[mid] < target && target <= nums[high])
                 {
                    low = mid + 1;  
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
}