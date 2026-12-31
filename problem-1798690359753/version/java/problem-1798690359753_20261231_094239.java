// Last updated: 31/12/2026, 09:42:39
1class Solution {
2    public boolean backspaceCompare(String s, String t) {
3        StringBuilder sb1 = new StringBuilder();
4        StringBuilder sb2 = new StringBuilder();
5        type(sb1, s);
6        type(sb2, t);
7        return sb1.toString().equals(sb2.toString());
8    }
9    public void type(StringBuilder sb, String s) {
10        int j = 0;
11        for (int i = 0; i < s.length(); i++) {
12            if (s.charAt(i) != '#') {
13                sb.append(s.charAt(i));
14                j++;
15            } else if (j > 0) {
16                sb.deleteCharAt(j - 1);
17                j--;
18            }
19        }
20    }
21}