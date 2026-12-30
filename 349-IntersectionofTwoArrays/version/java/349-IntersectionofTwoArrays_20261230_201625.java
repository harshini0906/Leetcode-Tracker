// Last updated: 30/12/2026, 20:16:25
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        Set<Integer> set=new HashSet<>();
4        for(int num:nums1) {
5            set.add(num);
6        }
7        Set<Integer> res=new HashSet<>();
8        for(int num:nums2) {
9            if(set.contains(num)) res.add(num);
10        }
11        int[] arr=new int[res.size()];
12        int i=0;
13        for(int num: res){
14            arr[i++]=num;
15        }
16        return arr;
17    }
18}