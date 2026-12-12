class Solution {
    public boolean checkDivisibility(int n) {
        String s = String.valueOf(n);
        int sum = 0;
        int product = 1;
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            sum += digit;
            product *= digit;
        }
        int total = sum + product;
        return n % total == 0;
    }
}