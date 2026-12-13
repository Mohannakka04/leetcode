class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] ch = s.toCharArray();
        for(int i=1;i<n;i+=2)
        {
            int shift = ch[i] - '0';
            ch[i] = (char) (ch[i-1] + shift);
        }
        return new String(ch);
    }
}