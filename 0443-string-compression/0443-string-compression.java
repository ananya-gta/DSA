class Solution {
    public int compress(char[] chars) {
        int i = 0, n = chars.length;
        int idx = 0; // to store in-place

        while (i < n) {
            int j = i;
            char currCh = chars[i];
            while ( j < n && chars[j] == currCh) {
                j++;
            }

            chars[idx] = currCh;
            idx++;

            int count = j - i;
            // store this count in-place in chars array
            if (count > 1)
                for (char ch : String.valueOf(count).toCharArray()) {
                    chars[idx] = ch;
                    idx++;
                }

            // move to next new char
            i = j;

        }

        return idx;

    }
}