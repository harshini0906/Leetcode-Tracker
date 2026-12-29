// Last updated: 29/12/2026, 20:55:43
1class Solution {
2    public int[][] merge(int[][] intervals) {
3        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
4        List<int[]>merged=new ArrayList<>();
5        int[] prev=intervals[0];
6        for(int i=1; i<intervals.length; i++) {
7            if(intervals[i][0]<=prev[1]) prev[1]=Math.max(prev[1],intervals[i][1]);
8            else {
9                merged.add(prev);
10                prev=intervals[i];
11            }
12        }
13        merged.add(prev);
14        return merged.toArray(new int[merged.size()][]);
15    }
16}