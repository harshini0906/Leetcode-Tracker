// Last updated: 29/12/2026, 20:59:15
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        int n1 = nums1.length, n2 = nums2.length;
4        
5        // Ensure nums1 is the smaller array for simplicity
6        if (n1 > n2)
7            return findMedianSortedArrays(nums2, nums1);
8        
9        int n = n1 + n2;
10        int left = (n1 + n2 + 1) / 2; // Calculate the left partition size
11        int low = 0, high = n1;
12        
13        while (low <= high) {
14            int mid1 = (low + high) >> 1; // Calculate mid index for nums1
15            int mid2 = left - mid1; // Calculate mid index for nums2
16            
17            int l1 = Integer.MIN_VALUE, l2 = Integer.MIN_VALUE, r1 = Integer.MAX_VALUE, r2 = Integer.MAX_VALUE;
18            
19            // Determine values of l1, l2, r1, and r2
20            if (mid1 < n1)
21                r1 = nums1[mid1];
22            if (mid2 < n2)
23                r2 = nums2[mid2];
24            if (mid1 - 1 >= 0)
25                l1 = nums1[mid1 - 1];
26            if (mid2 - 1 >= 0)
27                l2 = nums2[mid2 - 1];
28            
29            if (l1 <= r2 && l2 <= r1) {
30                // The partition is correct, we found the median
31                if (n % 2 == 1)
32                    return Math.max(l1, l2);
33                else
34                    return ((double)(Math.max(l1, l2) + Math.min(r1, r2))) / 2.0;
35            }
36            else if (l1 > r2) {
37                // Move towards the left side of nums1
38                high = mid1 - 1;
39            }
40            else {
41                // Move towards the right side of nums1
42                low = mid1 + 1;
43            }
44        }
45        
46        return 0; // If the code reaches here, the input arrays were not sorted.
47    }
48}