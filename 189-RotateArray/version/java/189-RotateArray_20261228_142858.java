// Last updated: 28/12/2026, 14:28:58
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n=nums.length;
4        int temp[]=new int[n];
5        for(int i=0; i<n; i++) {
6            temp[(i+k)%n]=nums[i];
7        }
8        for(int i=0; i<n; i++) {
9            nums[i]=temp[i];
10        }
11    }
12}