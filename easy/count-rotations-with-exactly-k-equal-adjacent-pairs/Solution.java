class Solution {
    public int countRotations(String s, int k) {
        int n = s.length();

        // Compute base score (adjacent equal pairs in original string)
        int base = 0;
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                base++;
            }
        }

        // Check if first and last characters are equal (wrap-around pair)
        int wrap = (s.charAt(0) == s.charAt(n - 1)) ? 1 : 0;

        int count = 0;

        // p = 0 (no rotation)
        if (base == k) {
            count++;
        }

        // p = 1 to n-1
        for (int p = 1; p < n; p++) {
            // Loss at the cut point: pair (s[p-1], s[p])
            int loss = (s.charAt(p - 1) == s.charAt(p)) ? 1 : 0;

            // Score for rotation by p
            int score = base - loss + wrap;

            if (score == k) {
                count++;
            }
        }

        return count;
    }
}
