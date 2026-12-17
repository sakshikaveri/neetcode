class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hash = new HashMap<>();

        for (int num : nums) {
            hash.put(num, hash.getOrDefault(num, 0) + 1);
        }

        // creating an array with the count of elements as the index it's size is lenght+1 because K
        // can never be greater than the number of elements here
        ArrayList<Integer>[] buckets = new ArrayList[nums.length + 1];

        // adding the elements as per their count in the array
        for (int number : hash.keySet()) {
            int frequency = hash.get(number);

            if (buckets[frequency] == null) {
                buckets[frequency] = new ArrayList<>();
            }

            buckets[frequency].add(number);
        }
        // Collect top K frequent numbers -  go in the decreasing order
        int[] result = new int[k];
        int index = 0;

        for (int i = buckets.length - 1; i >= 0; i--) {
            if (buckets[i] != null) {
                for (int number : buckets[i]) {
                    result[index++] = number;

                    if (index == k) {
                        return result;
                    }
                }
            }
        }
        return result;
    }
}
