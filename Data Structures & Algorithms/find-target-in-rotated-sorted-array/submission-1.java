class Solution {
    public int search(int[] nums, int target) {
    int lo = 0;
    int hi = nums.length - 1;

    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;

        if (nums[mid] == target) {
            return mid;
        }

        if (nums[lo] <= nums[mid]) {
            // LEFT half [lo..mid] is sorted
            if (nums[lo] <= target && target < nums[mid]) {
                hi = mid - 1;              // target is inside the sorted left half
            } else {
                lo = mid + 1;              // not in the left half → go right
            }
        } else {
            // RIGHT half [mid..hi] is sorted
            if (nums[mid] < target && target <= nums[hi]) {
                lo = mid + 1;              // target is inside the sorted right half
            } else {
                hi = mid - 1;              // not in the right half → go left
            }
        }
    }
    return -1;
}
}
