// Last updated: 30/12/2026, 11:51:19
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        int n=nums.length;
4        for(int i=0; i<n; i++) {
5            for(int j=i+1; j<n; j++) {
6                if(nums[i]+nums[j]==target) return new int[]{i,j};
7            }
8        }
9        return new int[]{};
10    }
11}