// Last updated: 28/12/2026, 11:44:49
1class Solution {
2    public int arraySign(int[] nums) {
3        int n=nums.length;
4        int neg=0;
5        for(int i=0; i<n; i++) {
6            if(nums[i]==0) return 0;
7            if(nums[i]<0) neg++;
8        }
9        if(neg%2==0) return 1;
10        else return -1;
11    }
12}