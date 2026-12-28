// Last updated: 28/12/2026, 16:06:19
1class Solution {
2    public boolean checkEqualPartitions(int[] nums, long target) {
3        return solve(0,1,1,nums,target);
4    }
5    public boolean solve(int ind, long proda, long prodb, int[] nums, long target) {
6        if(ind==nums.length) return proda==target && prodb==target;
7        if(proda>target || prodb>target) return false;
8        return solve(ind+1, proda*nums[ind], prodb, nums, target) || solve(ind+1, proda, prodb*nums[ind], nums, target);
9    }
10}