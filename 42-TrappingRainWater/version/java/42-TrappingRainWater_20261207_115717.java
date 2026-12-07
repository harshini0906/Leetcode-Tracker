// Last updated: 07/12/2026, 11:57:17
1class Solution {
2    public int trap(int[] height) {
3        int n=height.length;
4        int prefix[]=new int[n];
5        int suffix[]=new int[n];
6        prefix[0]=height[0];
7        suffix[n-1]=height[n-1];
8        for(int i=1; i<n; i++) {
9            prefix[i]=Math.max(prefix[i-1],height[i]);
10        }
11        for(int i=n-2; i>=0; i--) {
12            suffix[i]=Math.max(suffix[i+1],height[i]);
13        }
14        int ans=0;
15        for(int i=0; i<n; i++) {
16            ans+=Math.min(prefix[i],suffix[i]);
17            ans=ans-height[i];
18        }
19        return ans;
20    }
21}