class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();
        int rank = 1;

        for (int num : sorted) {
            if (!map.containsKey(num)) {
                map.put(num, rank++);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = map.get(arr[i]);
        }

        // Time: O(n log n), Space: O(n)
        return arr;
    }
}

// sorting + hashmap

/*
Clone the original array and sort it.

Assign ranks starting from 1 to each unique element.

Store element-to-rank mapping in a HashMap.

Replace each original element with its rank
 */