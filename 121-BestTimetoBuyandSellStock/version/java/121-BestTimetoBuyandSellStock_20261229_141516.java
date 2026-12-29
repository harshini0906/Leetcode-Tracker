// Last updated: 29/12/2026, 14:15:16
1class Solution {
2    public int maxProfit(int[] prices) {
3        int n=prices.length;
4        if(n<=1) return 0;
5        int min=prices[0];
6        int maxp=0;
7        for(int i=0; i<n; i++) {
8            if(prices[i]<min) {
9                min=prices[i];
10            }
11            else{
12                int prof=prices[i]-min;
13                if(prof>maxp) maxp=prof;
14            }
15        }
16        return maxp;
17    }
18}