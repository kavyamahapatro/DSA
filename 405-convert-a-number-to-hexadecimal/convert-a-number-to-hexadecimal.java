
class Solution {
    public String toHex(int num) {
        if (num == 0) {
            return "0";
        }

        char[] hex = "0123456789abcdef".toCharArray();
        StringBuilder result = new StringBuilder();

        while (num != 0) {
            int digit = num & 15;
            result.append(hex[digit]);
            num >>>= 4;
        }

        return result.reverse().toString();
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

/*

num & 15 extracts the last 4 bits.

Each 4 bits represent one hexadecimal digit.

num >>>= 4 performs an unsigned right shift.

Unsigned shifting handles negative numbers using their 32-bit two's complement representation.

Reverse the result because digits are extracted from right to left.

*/