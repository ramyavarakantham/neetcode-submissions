class Solution {
    public int findKthLargest(int[] nums, int k) {
        // kth largest element - evict the smallest - min heap
        Arrays.sort(nums);
        return nums[nums.length-k];
    }
}
