class Solution {
    public boolean isAnagram(String s, String t) {
        var sChars = s.toCharArray();
        var tChars = t.toCharArray();
        Arrays.sort(sChars);
        Arrays.sort(tChars);

        if (s.length() != t.length()) return false;

        return Arrays.equals(sChars, tChars);
    }
}
