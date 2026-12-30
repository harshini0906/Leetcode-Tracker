// Last updated: 30/12/2026, 20:19:17
1class Solution {
2    public boolean canJump(int[] nums) {
3       int reachable = 0;
4       for(int i = 0; i < nums.length; i ++) {
5           if(i > reachable) return false;
6           reachable = Math.max(reachable, i + nums[i]);
7       } 
8       return true;
9    }
10}