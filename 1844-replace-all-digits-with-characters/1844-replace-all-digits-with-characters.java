class Solution {
    public String replaceDigits(String s) {
        String str = "";
        int n = s.length();
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
            {
                str += s.charAt(i);
            }
            else{
                int x = Character.getNumericValue(s.charAt(i));
                str += (char) (s.charAt(i-1) + x);
            }
        }
        return str;
    }
}