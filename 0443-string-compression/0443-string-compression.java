class Solution {
    public int compress(char[] chars) {
        int i = 0, n = chars.length;
        int idx = 0; // to store in-place

        while (i < n) {
            int count = 0;
            char currCh = chars[i];
            while ( i < n && chars[i] == currCh) {
                i++;
                count++;
            }

            chars[idx] = currCh;
            idx++;

            // store this count in-place in chars array
            if (count > 1)
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[idx] = digit;
                    idx++;
                }
        }

        return idx;

    }
}