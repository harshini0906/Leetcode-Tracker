// Last updated: 30/12/2026, 20:17:03
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        int n=nums.length;
4        List<Integer> result=new ArrayList<>();
5        boolean[] seen=new boolean[n+1];
6        for(int num:nums) {
7            seen[num]=true;
8        }
9        for(int i=1; i<=n; i++) {
10            if(!seen[i]) result.add(i);
11        }
12        return result;
13    }
14}