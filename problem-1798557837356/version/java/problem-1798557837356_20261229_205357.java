// Last updated: 29/12/2026, 20:53:57
1class Solution {
2    public int maxArea(int[] height) {
3        int i=0,j=height.length-1;
4        int ans=0;
5        while(i<j) {
6            int h=Math.min(height[i],height[j]);
7            int w=j-i;
8            int area=h*w;
9            if (area>ans){ 
10                ans=area;
11            }
12            if (height[i]<height[j]) i++;
13            else j--;
14        }
15        return ans;
16    }
17}
18