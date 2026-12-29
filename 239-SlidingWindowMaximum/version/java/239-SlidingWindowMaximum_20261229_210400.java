// Last updated: 29/12/2026, 21:04:00
1class Solution {
2    public int[] maxSlidingWindow(int[] nums, int k) {
3       int n= nums.length;
4       int[] leftmax= new int [nums.length];
5       int[] rightmax= new int[n];
6       for(int i=0;i<nums.length;i++){
7        if(i%k==0){
8            leftmax[i]=nums[i];
9        }else{
10            leftmax[i]= Math.max(nums[i] , leftmax[i-1]);
11        }
12       }
13        for(int i=n-1;i>=0;i--){
14            if(i==n-1||(i+1)%k==0) rightmax[i]=nums[i];
15            else rightmax[i]= Math.max(rightmax[i+1] , nums[i]);
16        }
17        int[] ans= new int [n-k+1];
18        for(int i=0;i<ans.length;i++){
19            ans[i]= Math.max(leftmax[i+k-1] , rightmax[i]);
20        }
21       return ans;
22    }
23}
24