// Last updated: 30/12/2026, 20:18:46
1class Solution {
2    public void nextPermutation(int[] nums) {
3        int n = nums.length, i = n - 2;        
4        while (i >= 0 && nums[i] >= nums[i + 1]) {
5            i--;
6        }
7        if (i >= 0) {
8            int j = n - 1;
9            while (nums[j] <= nums[i]) {
10                j--;
11            }
12            int temp = nums[i];
13            nums[i] = nums[j];
14            nums[j] = temp;
15        }        
16        reverse(nums, i + 1, n - 1);
17    }
18    private void reverse(int[] nums, int start, int end) {
19        while (start < end) {
20            int temp = nums[start];
21            nums[start] = nums[end];
22            nums[end] = temp;
23            start++;
24            end--;
25        }
26    }
27}