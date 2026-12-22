// ==========================================================
// 1108. Defanging an IP Address
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.3 MB (Beats 59%)
// Link       : https://leetcode.com/problems/defanging-an-ip-address/
// ==========================================================

class Solution {
    public String defangIPaddr(String address) {
        StringBuilder sb = new StringBuilder();
        for(char ch:address.toCharArray()){
            if(ch == '.'){
                sb.append("[.]");
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}