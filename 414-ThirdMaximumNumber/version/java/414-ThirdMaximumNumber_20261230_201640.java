// Last updated: 30/12/2026, 20:16:40
1class Solution {
2    public int thirdMax(int[] nums) {
3        Arrays.sort(nums);
4        int n=nums.length;
5        int i=0;
6        for(int j=1; j<n; j++) {
7            if(nums[i]!=nums[j]) {
8                i++;
9                nums[i]=nums[j];
10            }
11        }
12        int unique=i+1;
13        if(unique>=3) return nums[unique-3];
14        return nums[unique-1];
15    }
16}