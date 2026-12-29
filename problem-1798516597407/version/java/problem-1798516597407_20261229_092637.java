// Last updated: 29/12/2026, 09:26:37
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int n=nums.length;
4        int i=0;
5        for(int j=0; j<n; j++) {
6            if(nums[j]!=val) {
7                nums[i]=nums[j];
8                i++;
9            }
10        }
11        return i;
12    }
13}