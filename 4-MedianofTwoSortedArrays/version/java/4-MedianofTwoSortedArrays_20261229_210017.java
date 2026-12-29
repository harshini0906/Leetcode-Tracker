// Last updated: 29/12/2026, 21:00:17
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        int n1 = nums1.length, n2 = nums2.length;
4        if (n1 > n2)
5            return findMedianSortedArrays(nums2, nums1);
6        int n = n1 + n2;
7        int left = (n1 + n2 + 1) / 2; 
8        int low = 0, high = n1;
9        while (low <= high) {
10            int mid1 = (low + high) >> 1; 
11            int mid2 = left - mid1; 
12            int l1 = Integer.MIN_VALUE, l2 = Integer.MIN_VALUE, r1 = Integer.MAX_VALUE, r2 = Integer.MAX_VALUE;
13            if (mid1 < n1)
14                r1 = nums1[mid1];
15            if (mid2 < n2)
16                r2 = nums2[mid2];
17            if (mid1 - 1 >= 0)
18                l1 = nums1[mid1 - 1];
19            if (mid2 - 1 >= 0)
20                l2 = nums2[mid2 - 1];
21            if (l1 <= r2 && l2 <= r1) {
22                if (n % 2 == 1)
23                    return Math.max(l1, l2);
24                else
25                    return ((double)(Math.max(l1, l2) + Math.min(r1, r2))) / 2.0;
26            }
27            else if (l1 > r2) {
28                high = mid1 - 1;
29            }
30            else {
31                low = mid1 + 1;
32            }
33        }
34        return 0; 
35    }
36}