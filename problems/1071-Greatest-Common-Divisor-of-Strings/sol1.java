// ==========================================================
// 1071. Greatest Common Divisor of Strings
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 95%)
// Memory     : 42.6 MB (Beats 96%)
// Link       : https://leetcode.com/problems/greatest-common-divisor-of-strings/
// ==========================================================

class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }
        int gcd = gcd(str1.length(), str2.length());

        return str1.substring(0, gcd);
    }

    int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}