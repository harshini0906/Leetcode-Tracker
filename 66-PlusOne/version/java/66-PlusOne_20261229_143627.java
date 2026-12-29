// Last updated: 29/12/2026, 14:36:27
1import java.math.BigInteger;
2class Solution {
3    public int[] plusOne(int[] digits) {
4        int n=digits.length;
5        BigInteger num=BigInteger.ZERO;
6        for(int d: digits) {
7            num=num.multiply(BigInteger.TEN).add(BigInteger.valueOf(d));
8        }
9        BigInteger res=num.add(BigInteger.ONE);
10        String s=String.valueOf(res);
11        int[] ans=new int[s.length()];
12        for(int i=0; i<s.length(); i++) {
13            ans[i]=s.charAt(i)-'0';
14        }
15        return ans;
16    }
17}