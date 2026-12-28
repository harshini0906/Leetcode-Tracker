// Last updated: 28/12/2026, 11:52:29
1class Solution {
2    public int arraySign(int[] nums) {
3        int n=nums.length;
4        int ans=1;
5        for(int i=0; i<n; i++) {
6            ans*=Integer.signum(nums[i]);
7        }
8        if(ans>0) return 1;
9        else if(ans<0) return -1;
10        else return 0;
11    }
12}