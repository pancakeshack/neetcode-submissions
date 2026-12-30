class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> pairs = new HashMap<>();

        for (String str : strs) {
            int[] counts = new int[26];
            for (char c : str.toCharArray()) counts[c - 'a']++;
            String key = Arrays.toString(counts);

            pairs.computeIfAbsent(key, k -> new ArrayList<>()).add(str);

        }

        return new ArrayList<>(pairs.values());
    }
}
