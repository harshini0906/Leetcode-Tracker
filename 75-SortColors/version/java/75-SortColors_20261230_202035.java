// Last updated: 30/12/2026, 20:20:35
1class Solution {
2    public void sortColors(int[] nums) {
3        int zc=0, oc=0, tc=0;
4        for(int x:nums) {
5            if(x==0) zc++;
6            else if(x==1) oc++;
7            else tc++;
8        }
9        int i=0;
10        while(zc-- >0) nums[i++]=0;
11        while(oc-- >0) nums[i++]=1;
12        while(tc-- >0) nums[i++]=2;
13    }
14}