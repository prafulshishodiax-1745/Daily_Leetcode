class Solution {
    public String replaceDigits(String s) {
        char ch1 , ch2 , ch3 ; int n1 , n2;
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < s.length() - 1; i += 2)
        {
            ch1 = s.charAt(i);
            n1 = (int)ch1 ;
            ch2 = s.charAt(i+1);
            n2 = ch2 - '0';
            ch3 = (char)(n1 + n2);
            sb.append(ch1).append(ch3);
        }
        if(s.length() % 2 != 0)
        sb.append(s.charAt(s.length() - 1));
       return sb.toString();
    }
}
