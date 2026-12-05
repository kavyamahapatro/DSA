
class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int[] map = new int[128];

        for (char c : jewels.toCharArray()) {
            map[c] = 1;
        }

        int count = 0;

        for (char c : stones.toCharArray()) {
            if (map[c] == 1) {
                count++;
            }
        }

        return count;
    }
}

// Time: O(J + S) | Space: O(1)
