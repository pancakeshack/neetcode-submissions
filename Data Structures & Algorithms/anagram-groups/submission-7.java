class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> pairs = new HashMap<>();

        for (String str : strs) {
            int[] counts = new int[26];
            for (char c : str.toCharArray()) counts[c - 'a']++;
            String key = Arrays.toString(counts);

            List<String> group = pairs.getOrDefault(key, new ArrayList<>());
            group.add(str);
            pairs.put(key, group);
        }

        return new ArrayList<>(pairs.values());
    }
}
