class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        ArrayList<Integer> sortedKeys = new ArrayList<>(map.keySet());
        sortedKeys.sort((a, b) -> Integer.compare(map.get(b), map.get(a)));
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = sortedKeys.get(i);
        }

        return result;
    }
}
