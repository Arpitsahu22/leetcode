class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";
        for (int i = 0; i < words.length; i++) {
            str = str + words[i];
            if (str.length() > s.length()) {
                return false;
            }
            if (str.equals(s)) {
                return true;
            }
        }
        return false;
    }
}