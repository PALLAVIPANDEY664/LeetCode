class Solution {
    public String reverseStr(String s, int k) {
        char[] c = s.toCharArray();
        for(int start = 0; start < c.length; start += 2*k){
            int l = start;
            int r = Math.min(start+k-1, c.length-1);
            while(l<r){
                char t = c[l];
                c[l++] = c[r];
                c[r--] = t; 
            }
        }
                    return new String(c);

    }
}