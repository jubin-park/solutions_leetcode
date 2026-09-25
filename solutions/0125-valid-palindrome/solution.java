class Solution {
    private static final char SPACE_FLAG = 0x20;

    public boolean isPalindrome(String s) {
        return isPalindromeRecursive(s, 0, s.length() - 1);
    }

    private static boolean isPalindromeRecursive(final String s, int left, int right) {
        while (left < right && !isAlphaNumeric(s.charAt(left))) {
            ++left;
        }
        while (left < right && !isAlphaNumeric(s.charAt(right))) {
            --right;
        }
        final boolean bSame = (s.charAt(left) | SPACE_FLAG) == (s.charAt(right) | SPACE_FLAG);
        if (!bSame || right - left <= 1) {
            return bSame;
        }
        return isPalindromeRecursive(s, left + 1, right - 1);
    }

    private static boolean isAlphaNumeric(char c) {
        c |= SPACE_FLAG;
        return c >= 'a' && c <= 'z' || c >= '0' && c <= '9';
    }
}
