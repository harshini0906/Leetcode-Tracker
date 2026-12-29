// Last updated: 29/12/2026, 15:00:45
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int n=nums.length;
4        int count=1;
5        for(int i=0; i<n-1; i++) {
6            if(nums[i]!=nums[i+1]) {
7                nums[count]=nums[i+1];
8                count++;
9            }
10        }
11        return count;
12    }
13}