// Last updated: 28/12/2026, 11:38:22
1class Solution {
2    public int arraySign(int[] nums) {
3        int neg=0;
4        for(int x:nums) {
5            if(x==0) return 0;
6            if(x<0) neg++;
7        }
8        if (neg%2==0) return 1;
9        else return -1;
10    }
11}