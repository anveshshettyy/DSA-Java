class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder res = new StringBuilder();
        for (String word : words) {
            res.append(word);
            if (res.length() >= s.length()) {
                break;
            }
        }
        return res.toString().equals(s) ? true : false;
    }
}