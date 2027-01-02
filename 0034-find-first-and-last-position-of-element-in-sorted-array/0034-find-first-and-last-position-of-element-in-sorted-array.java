class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr = {-1, -1};
        int low = 0, high = nums.length - 1;
        while (low <= high){
            int mid = (low + high) / 2;
            if (nums[mid] < target) low = mid + 1;
            else if (nums[mid] > target) high = mid - 1;
            else {
                arr[0] = mid;
                high = mid - 1;
            }
        }
        int low2 = 0, high2 = nums.length - 1;
        while (low2 <= high2){
            int mid2 = (low2 + high2) / 2;
            if (nums[mid2] < target) low2 = mid2 + 1;
            else if (nums[mid2] > target) high2 = mid2 - 1;
            else {
                arr[1] = mid2;
                low2 = mid2 + 1;
            }
        }
        return arr;
    }
}