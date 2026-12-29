// Last updated: 29/12/2026, 09:59:26
1class Solution {
2    public int majorityElement(int[] nums) {
3        int n=nums.length;
4        Arrays.sort(nums);
5        return nums[n/2];
6    }
7}