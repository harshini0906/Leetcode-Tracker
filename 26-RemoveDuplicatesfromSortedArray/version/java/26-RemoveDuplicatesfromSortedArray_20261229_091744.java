// Last updated: 29/12/2026, 09:17:44
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int n=nums.length;
4        int i=0;
5        for(int j=1; j<n; j++) {
6            if(nums[j]!=nums[i]) {
7                i++;
8                nums[i]=nums[j];
9            }
10        }
11        return i+1;
12    }
13}