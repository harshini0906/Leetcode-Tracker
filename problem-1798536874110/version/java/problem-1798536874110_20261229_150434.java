// Last updated: 29/12/2026, 15:04:34
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int n=nums.length;
4        int count=0;
5        for(int i=0; i<n; i++) {
6            if(nums[i]!=val) {
7                nums[count]=nums[i];
8                count++;
9            }
10        }
11        return count;
12    }
13}