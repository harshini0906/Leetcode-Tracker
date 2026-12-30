// Last updated: 30/12/2026, 20:28:20
1class Solution {
2    public int largestRectangleArea(int[] heights) {
3        int n = heights.length;
4        int maxArea = 0;
5        Stack<Integer> st = new Stack<>();
6        for(int i = 0; i <= n; i++){
7            int currHeight = i == n ? 0 : heights[i];
8            while(!st.isEmpty() && currHeight < heights[st.peek()]){
9                int top = st.pop(); 
10                int width = st.isEmpty() ? i : i - st.peek() - 1; 
11                int area = heights[top] * width; 
12                maxArea = Math.max(area, maxArea);
13            }
14            st.push(i);
15        }
16        return maxArea;
17    }
18}