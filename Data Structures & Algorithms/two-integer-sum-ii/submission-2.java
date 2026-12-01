class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> needed = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];
            Integer result = needed.get(num);
            if (result != null) {
                return new int[]{result, i + 1};
            }
            needed.put(target - num, i + 1);
        }
        return new int[]{};
    }
}
