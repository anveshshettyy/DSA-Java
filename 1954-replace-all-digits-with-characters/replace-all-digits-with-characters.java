class Solution {
    public String replaceDigits(String s) {
        StringBuilder res = new StringBuilder();
        for(int i=0; i<s.length(); i++) {
            char c = s.charAt(i);
            if(c >= 'a' && c <= 'z') {
                res.append(c);
            } else if(i>0) {
                char prev = s.charAt(i-1);
                res.append((char)((prev-'a') + (c - '0') + 'a'));
            }
        } 
        return res.toString();
    }
}