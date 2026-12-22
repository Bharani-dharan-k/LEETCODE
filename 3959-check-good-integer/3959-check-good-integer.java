class Solution {
    public boolean checkGoodInteger(int n) {
        String s = String.valueOf(n);
        int digitSum = 0;
        int squareSum = 0;
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            digitSum += digit;
            squareSum += digit * digit;
        }
        return squareSum - digitSum >= 50;
    }
}