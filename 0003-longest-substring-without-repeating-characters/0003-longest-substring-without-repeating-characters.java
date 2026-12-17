class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0, n = s.length(), maxL = 0;
        Set<Character> set = new HashSet<>();
        for (int j = 0; j < n; j++) {
            char ch = s.charAt(j);
            while (set.contains(ch)) {
                char chAtStartOfWindow = s.charAt(i);
                set.remove(chAtStartOfWindow);
                i++;
            }
            set.add(ch);
            maxL = Math.max(maxL, j - i + 1);
        }
        return maxL;
    }
}