class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> entries = new HashMap<>();
        for (String str: strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            entries.putIfAbsent(sorted, new ArrayList<>());
            entries.get(sorted).add(str);
        }
        List<List<String>> anagrams = new ArrayList<>();
        for (var entry : entries.entrySet()) {
            anagrams.add(entry.getValue());
        }
        return anagrams;
    }
}
