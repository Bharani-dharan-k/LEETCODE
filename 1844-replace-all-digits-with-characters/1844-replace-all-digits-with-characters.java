class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            int digit = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + digit);
        }
        return new String(chars);
    }
}